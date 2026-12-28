package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class nra implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public nra(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ora oraVar = (ora) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, ki6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = ek6.c(d2, d);
                        oraVar.O = c;
                        if (c == null) {
                            oraVar.O = "";
                        } else {
                            oraVar.O = "🌊 " + ((Object) oraVar.O);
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
                        oraVar.O = sb.toString();
                        String b = ek6.b(address.getCountryCode());
                        if (b != null && nz3.g(b) != null) {
                            oraVar.O = b + " " + ((Object) oraVar.O);
                        }
                    }
                } catch (Exception unused) {
                }
                nm.h3(new nra(oraVar, d, d2, (byte) 1));
                return;
            case 1:
                ora oraVar2 = (ora) this.b;
                double d3 = this.c;
                double d4 = this.d;
                oraVar2.L = d3;
                oraVar2.M = d4;
                oraVar2.K = false;
                CharSequence charSequence = oraVar2.O;
                hua huaVar = oraVar2.d;
                CharSequence m = nz3.m(charSequence, huaVar.getPaint().getFontMetricsInt(), false, null, 0);
                oraVar2.O = m;
                huaVar.l(m, false);
                return;
            default:
                ((a62) this.b).w0(this.c, this.d);
                return;
        }
    }
}
