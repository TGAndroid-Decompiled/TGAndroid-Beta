package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class esa implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public esa(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gsa gsaVar = (gsa) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, kh6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = ej6.c(d2, d);
                        gsaVar.L = c;
                        if (c == null) {
                            gsaVar.L = "";
                        } else {
                            gsaVar.L = "🌊 " + ((Object) gsaVar.L);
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
                        gsaVar.L = sb.toString();
                        String b = ej6.b(address.getCountryCode());
                        if (b != null && dy3.g(b) != null) {
                            gsaVar.L = b + " " + ((Object) gsaVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                bm.f3(new esa(gsaVar, d, d2, (byte) 1));
                return;
            case 1:
                gsa gsaVar2 = (gsa) this.b;
                double d3 = this.c;
                double d4 = this.d;
                gsaVar2.I = d3;
                gsaVar2.J = d4;
                gsaVar2.H = false;
                CharSequence charSequence = gsaVar2.L;
                qua quaVar = gsaVar2.d;
                CharSequence m = dy3.m(charSequence, quaVar.getPaint().getFontMetricsInt(), false, null, 0);
                gsaVar2.L = m;
                quaVar.l(m, false);
                return;
            default:
                ((l62) this.b).v0(this.c, this.d);
                return;
        }
    }
}
