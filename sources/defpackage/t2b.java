package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class t2b implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public t2b(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                u2b u2bVar = (u2b) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, xo6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = sq6.c(d2, d);
                        u2bVar.O = c;
                        if (c == null) {
                            u2bVar.O = "";
                        } else {
                            u2bVar.O = "🌊 " + ((Object) u2bVar.O);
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
                        u2bVar.O = sb.toString();
                        String b = sq6.b(address.getCountryCode());
                        if (b != null && u24.g(b) != null) {
                            u2bVar.O = b + " " + ((Object) u2bVar.O);
                        }
                    }
                } catch (Exception unused) {
                }
                cn.g3(new t2b(u2bVar, d, d2, (byte) 1));
                return;
            case 1:
                u2b u2bVar2 = (u2b) this.b;
                double d3 = this.c;
                double d4 = this.d;
                u2bVar2.L = d3;
                u2bVar2.M = d4;
                u2bVar2.K = false;
                CharSequence charSequence = u2bVar2.O;
                p5b p5bVar = u2bVar2.d;
                CharSequence m = u24.m(charSequence, p5bVar.getPaint().getFontMetricsInt(), false, null, 0);
                u2bVar2.O = m;
                p5bVar.l(m, false);
                return;
            default:
                ((h82) this.b).w0(this.c, this.d);
                return;
        }
    }
}
