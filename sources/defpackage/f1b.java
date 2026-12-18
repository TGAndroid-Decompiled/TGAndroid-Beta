package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class f1b implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public f1b(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                g1b g1bVar = (g1b) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, on6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = jp6.c(d2, d);
                        g1bVar.O = c;
                        if (c == null) {
                            g1bVar.O = "";
                        } else {
                            g1bVar.O = "🌊 " + ((Object) g1bVar.O);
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
                        g1bVar.O = sb.toString();
                        String b = jp6.b(address.getCountryCode());
                        if (b != null && m14.g(b) != null) {
                            g1bVar.O = b + " " + ((Object) g1bVar.O);
                        }
                    }
                } catch (Exception unused) {
                }
                cm.f3(new f1b(g1bVar, d, d2, (byte) 1));
                return;
            case 1:
                g1b g1bVar2 = (g1b) this.b;
                double d3 = this.c;
                double d4 = this.d;
                g1bVar2.L = d3;
                g1bVar2.M = d4;
                g1bVar2.K = false;
                CharSequence charSequence = g1bVar2.O;
                t3b t3bVar = g1bVar2.d;
                CharSequence m = m14.m(charSequence, t3bVar.getPaint().getFontMetricsInt(), false, null, 0);
                g1bVar2.O = m;
                t3bVar.l(m, false);
                return;
            default:
                ((k72) this.b).v0(this.c, this.d);
                return;
        }
    }
}
