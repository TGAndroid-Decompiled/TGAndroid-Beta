package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class kta implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public kta(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                lta ltaVar = (lta) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, ii6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = ck6.c(d2, d);
                        ltaVar.L = c;
                        if (c == null) {
                            ltaVar.L = "";
                        } else {
                            ltaVar.L = "🌊 " + ((Object) ltaVar.L);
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
                        ltaVar.L = sb.toString();
                        String b = ck6.b(address.getCountryCode());
                        if (b != null && ry3.g(b) != null) {
                            ltaVar.L = b + " " + ((Object) ltaVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                bm.f3(new kta(ltaVar, d, d2, (byte) 1));
                return;
            case 1:
                lta ltaVar2 = (lta) this.b;
                double d3 = this.c;
                double d4 = this.d;
                ltaVar2.I = d3;
                ltaVar2.J = d4;
                ltaVar2.H = false;
                CharSequence charSequence = ltaVar2.L;
                wva wvaVar = ltaVar2.d;
                CharSequence m = ry3.m(charSequence, wvaVar.getPaint().getFontMetricsInt(), false, null, 0);
                ltaVar2.L = m;
                wvaVar.l(m, false);
                return;
            default:
                ((i62) this.b).w0(this.c, this.d);
                return;
        }
    }
}
