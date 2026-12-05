package defpackage;

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
public final class vqa implements Runnable {
    public final byte a;
    public final FrameLayout b;
    public final double c;
    public final double d;

    public vqa(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                xqa xqaVar = (xqa) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, ag6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = uh6.c(d2, d);
                        xqaVar.L = c;
                        if (c == null) {
                            xqaVar.L = "";
                        } else {
                            xqaVar.L = "🌊 " + ((Object) xqaVar.L);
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
                        xqaVar.L = sb.toString();
                        String b = uh6.b(address.getCountryCode());
                        if (b != null && ux3.g(b) != null) {
                            xqaVar.L = b + " " + ((Object) xqaVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                pl.e3(new vqa(xqaVar, d, d2, (byte) 1));
                return;
            case 1:
                xqa xqaVar2 = (xqa) this.b;
                double d3 = this.c;
                double d4 = this.d;
                xqaVar2.I = d3;
                xqaVar2.J = d4;
                xqaVar2.H = false;
                CharSequence charSequence = xqaVar2.L;
                gta gtaVar = xqaVar2.d;
                CharSequence m = ux3.m(charSequence, gtaVar.getPaint().getFontMetricsInt(), false, null, 0);
                xqaVar2.L = m;
                gtaVar.l(m, false);
                return;
            default:
                ((c62) this.b).v0(this.c, this.d);
                return;
        }
    }
}
