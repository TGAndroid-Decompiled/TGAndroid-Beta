package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class uma implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public uma(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                vma vmaVar = (vma) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, nd6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = hf6.c(d2, d);
                        vmaVar.L = c;
                        if (c == null) {
                            vmaVar.L = "";
                        } else {
                            vmaVar.L = "🌊 " + ((Object) vmaVar.L);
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
                        vmaVar.L = sb.toString();
                        String b = hf6.b(address.getCountryCode());
                        if (b != null && uw3.g(b) != null) {
                            vmaVar.L = b + " " + ((Object) vmaVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                hm.c3(new uma(vmaVar, d, d2, (byte) 1));
                return;
            case 1:
                vma vmaVar2 = (vma) this.b;
                double d3 = this.c;
                double d4 = this.d;
                vmaVar2.I = d3;
                vmaVar2.J = d4;
                vmaVar2.H = false;
                CharSequence charSequence = vmaVar2.L;
                yoa yoaVar = vmaVar2.d;
                CharSequence m = uw3.m(charSequence, yoaVar.getPaint().getFontMetricsInt(), false, null, 0);
                vmaVar2.L = m;
                yoaVar.l(m, false);
                return;
            default:
                ((t52) this.b).g0(this.c, this.d);
                return;
        }
    }
}
