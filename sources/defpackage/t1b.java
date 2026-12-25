package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class t1b implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public t1b(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                u1b u1bVar = (u1b) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, uo6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = pq6.c(d2, d);
                        u1bVar.O = c;
                        if (c == null) {
                            u1bVar.O = "";
                        } else {
                            u1bVar.O = "🌊 " + ((Object) u1bVar.O);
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
                        u1bVar.O = sb.toString();
                        String b = pq6.b(address.getCountryCode());
                        if (b != null && s24.g(b) != null) {
                            u1bVar.O = b + " " + ((Object) u1bVar.O);
                        }
                    }
                } catch (Exception unused) {
                }
                cn.g3(new t1b(u1bVar, d, d2, (byte) 1));
                return;
            case 1:
                u1b u1bVar2 = (u1b) this.b;
                double d3 = this.c;
                double d4 = this.d;
                u1bVar2.L = d3;
                u1bVar2.M = d4;
                u1bVar2.K = false;
                CharSequence charSequence = u1bVar2.O;
                q4b q4bVar = u1bVar2.d;
                CharSequence m = s24.m(charSequence, q4bVar.getPaint().getFontMetricsInt(), false, null, 0);
                u1bVar2.O = m;
                q4bVar.l(m, false);
                return;
            default:
                ((f82) this.b).w0(this.c, this.d);
                return;
        }
    }
}
