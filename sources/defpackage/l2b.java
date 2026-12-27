package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class l2b implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public l2b(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                m2b m2bVar = (m2b) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, qo6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = lq6.c(d2, d);
                        m2bVar.O = c;
                        if (c == null) {
                            m2bVar.O = "";
                        } else {
                            m2bVar.O = "🌊 " + ((Object) m2bVar.O);
                        }
                    } else {
                        Address address = fromLocation.get(0);
                        StringBuilder sb = new StringBuilder();
                        HashSet hashSet = new HashSet();
                        hashSet.add(address.getSubAdminArea());
                        hashSet.add(address.getAdminArea());
                        hashSet.add(address.getLocality());
                        hashSet.add(address.getCountryName());
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            if (!TextUtils.isEmpty(str)) {
                                if (sb.length() > 0) {
                                    sb.append(", ");
                                }
                                sb.append(str);
                            }
                        }
                        m2bVar.O = sb.toString();
                        String b = lq6.b(address.getCountryCode());
                        if (b != null && p24.g(b) != null) {
                            m2bVar.O = b + " " + ((Object) m2bVar.O);
                        }
                    }
                } catch (Exception unused) {
                }
                an.h3(new l2b(m2bVar, d, d2, (byte) 1));
                return;
            case 1:
                m2b m2bVar2 = (m2b) this.b;
                double d3 = this.c;
                double d4 = this.d;
                m2bVar2.L = d3;
                m2bVar2.M = d4;
                m2bVar2.K = false;
                CharSequence charSequence = m2bVar2.O;
                i5b i5bVar = m2bVar2.d;
                CharSequence m = p24.m(charSequence, i5bVar.getPaint().getFontMetricsInt(), false, null, 0);
                m2bVar2.O = m;
                i5bVar.l(m, false);
                return;
            default:
                ((a82) this.b).w0(this.c, this.d);
                return;
        }
    }
}
