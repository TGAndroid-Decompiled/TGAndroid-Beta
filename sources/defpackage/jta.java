package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class jta implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public jta(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                kta ktaVar = (kta) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, hi6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = bk6.c(d2, d);
                        ktaVar.L = c;
                        if (c == null) {
                            ktaVar.L = "";
                        } else {
                            ktaVar.L = "🌊 " + ((Object) ktaVar.L);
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
                        ktaVar.L = sb.toString();
                        String b = bk6.b(address.getCountryCode());
                        if (b != null && qy3.g(b) != null) {
                            ktaVar.L = b + " " + ((Object) ktaVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                bm.f3(new jta(ktaVar, d, d2, (byte) 1));
                return;
            case 1:
                kta ktaVar2 = (kta) this.b;
                double d3 = this.c;
                double d4 = this.d;
                ktaVar2.I = d3;
                ktaVar2.J = d4;
                ktaVar2.H = false;
                CharSequence charSequence = ktaVar2.L;
                vva vvaVar = ktaVar2.d;
                CharSequence m = qy3.m(charSequence, vvaVar.getPaint().getFontMetricsInt(), false, null, 0);
                ktaVar2.L = m;
                vvaVar.l(m, false);
                return;
            default:
                ((i62) this.b).w0(this.c, this.d);
                return;
        }
    }
}
