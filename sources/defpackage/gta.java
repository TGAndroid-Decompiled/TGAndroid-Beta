package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class gta implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public gta(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hta htaVar = (hta) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, fj6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = zk6.c(d2, d);
                        htaVar.O = c;
                        if (c == null) {
                            htaVar.O = "";
                        } else {
                            htaVar.O = "🌊 " + ((Object) htaVar.O);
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
                        htaVar.O = sb.toString();
                        String b = zk6.b(address.getCountryCode());
                        if (b != null && oz3.g(b) != null) {
                            htaVar.O = b + " " + ((Object) htaVar.O);
                        }
                    }
                } catch (Exception unused) {
                }
                nm.h3(new gta(htaVar, d, d2, (byte) 1));
                return;
            case 1:
                hta htaVar2 = (hta) this.b;
                double d3 = this.c;
                double d4 = this.d;
                htaVar2.L = d3;
                htaVar2.M = d4;
                htaVar2.K = false;
                CharSequence charSequence = htaVar2.O;
                bwa bwaVar = htaVar2.d;
                CharSequence m = oz3.m(charSequence, bwaVar.getPaint().getFontMetricsInt(), false, null, 0);
                htaVar2.O = m;
                bwaVar.l(m, false);
                return;
            default:
                ((b62) this.b).w0(this.c, this.d);
                return;
        }
    }
}
