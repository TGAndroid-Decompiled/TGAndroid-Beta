package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class opa implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public opa(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qpa qpaVar = (qpa) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, pf6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = jh6.c(d2, d);
                        qpaVar.L = c;
                        if (c == null) {
                            qpaVar.L = "";
                        } else {
                            qpaVar.L = "🌊 " + ((Object) qpaVar.L);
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
                        qpaVar.L = sb.toString();
                        String b = jh6.b(address.getCountryCode());
                        if (b != null && sx3.g(b) != null) {
                            qpaVar.L = b + " " + ((Object) qpaVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                ol.d3(new opa(qpaVar, d, d2, (byte) 1));
                return;
            case 1:
                qpa qpaVar2 = (qpa) this.b;
                double d3 = this.c;
                double d4 = this.d;
                qpaVar2.I = d3;
                qpaVar2.J = d4;
                qpaVar2.H = false;
                CharSequence charSequence = qpaVar2.L;
                ura uraVar = qpaVar2.d;
                CharSequence m = sx3.m(charSequence, uraVar.getPaint().getFontMetricsInt(), false, null, 0);
                qpaVar2.L = m;
                uraVar.l(m, false);
                return;
            default:
                ((c62) this.b).v0(this.c, this.d);
                return;
        }
    }
}
