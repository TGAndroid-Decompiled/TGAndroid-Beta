package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class gta implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public gta(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hta htaVar = (hta) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, fi6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = zj6.c(d2, d);
                        htaVar.L = c;
                        if (c == null) {
                            htaVar.L = "";
                        } else {
                            htaVar.L = "🌊 " + ((Object) htaVar.L);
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
                        htaVar.L = sb.toString();
                        String b = zj6.b(address.getCountryCode());
                        if (b != null && oy3.g(b) != null) {
                            htaVar.L = b + " " + ((Object) htaVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                bm.f3(new gta(htaVar, d, d2, (byte) 1));
                return;
            case 1:
                hta htaVar2 = (hta) this.b;
                double d3 = this.c;
                double d4 = this.d;
                htaVar2.I = d3;
                htaVar2.J = d4;
                htaVar2.H = false;
                CharSequence charSequence = htaVar2.L;
                sva svaVar = htaVar2.d;
                CharSequence m = oy3.m(charSequence, svaVar.getPaint().getFontMetricsInt(), false, null, 0);
                htaVar2.L = m;
                svaVar.l(m, false);
                return;
            default:
                ((i62) this.b).w0(this.c, this.d);
                return;
        }
    }
}
