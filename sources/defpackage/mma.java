package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class mma implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public mma(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                nma nmaVar = (nma) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, rf6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = ih6.c(d2, d);
                        nmaVar.O = c;
                        if (c == null) {
                            nmaVar.O = "";
                        } else {
                            nmaVar.O = "🌊 " + ((Object) nmaVar.O);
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
                        nmaVar.O = sb.toString();
                        String b = ih6.b(address.getCountryCode());
                        if (b != null && wx3.g(b) != null) {
                            nmaVar.O = b + " " + ((Object) nmaVar.O);
                        }
                    }
                } catch (Exception unused) {
                }
                pm.h3(new mma(nmaVar, d, d2, (byte) 1));
                return;
            case 1:
                nma nmaVar2 = (nma) this.b;
                double d3 = this.c;
                double d4 = this.d;
                nmaVar2.L = d3;
                nmaVar2.M = d4;
                nmaVar2.K = false;
                CharSequence charSequence = nmaVar2.O;
                kpa kpaVar = nmaVar2.d;
                CharSequence m = wx3.m(charSequence, kpaVar.getPaint().getFontMetricsInt(), false, null, 0);
                nmaVar2.O = m;
                kpaVar.l(m, false);
                return;
            default:
                ((x42) this.b).v0(this.c, this.d);
                return;
        }
    }
}
