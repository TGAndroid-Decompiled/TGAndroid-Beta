package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class npa implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public npa(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ppa ppaVar = (ppa) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, of6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = ih6.c(d2, d);
                        ppaVar.L = c;
                        if (c == null) {
                            ppaVar.L = "";
                        } else {
                            ppaVar.L = "🌊 " + ((Object) ppaVar.L);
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
                        ppaVar.L = sb.toString();
                        String b = ih6.b(address.getCountryCode());
                        if (b != null && sx3.g(b) != null) {
                            ppaVar.L = b + " " + ((Object) ppaVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                ol.d3(new npa(ppaVar, d, d2, (byte) 1));
                return;
            case 1:
                ppa ppaVar2 = (ppa) this.b;
                double d3 = this.c;
                double d4 = this.d;
                ppaVar2.I = d3;
                ppaVar2.J = d4;
                ppaVar2.H = false;
                CharSequence charSequence = ppaVar2.L;
                tra traVar = ppaVar2.d;
                CharSequence m = sx3.m(charSequence, traVar.getPaint().getFontMetricsInt(), false, null, 0);
                ppaVar2.L = m;
                traVar.l(m, false);
                return;
            default:
                ((c62) this.b).v0(this.c, this.d);
                return;
        }
    }
}
