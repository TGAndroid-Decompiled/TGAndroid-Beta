package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class dva implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public dva(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                eva evaVar = (eva) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, wi6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = qk6.c(d2, d);
                        evaVar.L = c;
                        if (c == null) {
                            evaVar.L = "";
                        } else {
                            evaVar.L = "🌊 " + ((Object) evaVar.L);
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
                        evaVar.L = sb.toString();
                        String b = qk6.b(address.getCountryCode());
                        if (b != null && sy3.g(b) != null) {
                            evaVar.L = b + " " + ((Object) evaVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                bm.g3(new dva(evaVar, d, d2, (byte) 1));
                return;
            case 1:
                eva evaVar2 = (eva) this.b;
                double d3 = this.c;
                double d4 = this.d;
                evaVar2.I = d3;
                evaVar2.J = d4;
                evaVar2.H = false;
                CharSequence charSequence = evaVar2.L;
                xxa xxaVar = evaVar2.d;
                CharSequence m = sy3.m(charSequence, xxaVar.getPaint().getFontMetricsInt(), false, null, 0);
                evaVar2.L = m;
                xxaVar.l(m, false);
                return;
            default:
                ((c62) this.b).w0(this.c, this.d);
                return;
        }
    }
}
