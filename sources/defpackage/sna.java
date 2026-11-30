package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class sna implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public sna(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                tna tnaVar = (tna) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, xd6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = rf6.c(d2, d);
                        tnaVar.L = c;
                        if (c == null) {
                            tnaVar.L = "";
                        } else {
                            tnaVar.L = "🌊 " + ((Object) tnaVar.L);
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
                        tnaVar.L = sb.toString();
                        String b = rf6.b(address.getCountryCode());
                        if (b != null && bw3.g(b) != null) {
                            tnaVar.L = b + " " + ((Object) tnaVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                hl.d3(new sna(tnaVar, d, d2, (byte) 1));
                return;
            case 1:
                tna tnaVar2 = (tna) this.b;
                double d3 = this.c;
                double d4 = this.d;
                tnaVar2.I = d3;
                tnaVar2.J = d4;
                tnaVar2.H = false;
                CharSequence charSequence = tnaVar2.L;
                xpa xpaVar = tnaVar2.d;
                CharSequence m = bw3.m(charSequence, xpaVar.getPaint().getFontMetricsInt(), false, null, 0);
                tnaVar2.L = m;
                xpaVar.l(m, false);
                return;
            default:
                ((x42) this.b).g0(this.c, this.d);
                return;
        }
    }
}
