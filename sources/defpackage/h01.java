package defpackage;

import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class h01 {
    public final boolean a;
    public boolean b;
    public boolean c;
    public int d;
    public final Object e;
    public Object f;
    public final Object g;

    public h01(ugf ugfVar, boolean z) {
        this.g = ugfVar;
        this.e = new ArrayList();
        this.f = "";
        this.d = -1;
        this.a = z;
    }

    public final void a() {
        String replace;
        String str;
        String str2;
        ugf ugfVar = (ugf) this.g;
        if (!this.b && !this.c) {
            this.b = true;
            kh9 kh9Var = ugfVar.S1;
            kh9Var.getClass();
            ?? tLMethod = new TLMethod();
            tLMethod.gift_ids = new ArrayList<>();
            tLMethod.attributes = new ArrayList<>();
            tLMethod.offerable = this.a;
            tLMethod.offset = (String) this.f;
            tLMethod.limit = 30;
            ArrayList<Long> arrayList = tLMethod.gift_ids;
            ArrayList arrayList2 = kh9Var.b;
            arrayList.addAll(arrayList2);
            boolean n = kh9Var.n();
            kh9Var.k(tLMethod.attributes, !n);
            if (!TextUtils.isEmpty(kh9Var.c)) {
                boolean startsWith = kh9Var.c.startsWith("#");
                String str3 = kh9Var.c;
                if (startsWith) {
                    replace = str3.substring(1).replace(",", "");
                } else {
                    replace = str3.replace(",", "");
                }
                if (replace.matches("\\d{1,9}")) {
                    tLMethod.gift_num = Integer.parseInt(replace);
                } else {
                    String lowerCase = kh9Var.c.toLowerCase();
                    int i = 0;
                    if (!n && kh9Var.m.isEmpty()) {
                        ArrayList arrayList3 = kh9Var.h;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            vwc vwcVar = (vwc) obj;
                            if (vwcVar.document != null && (str2 = vwcVar.name) != null && str2.toLowerCase().contains(lowerCase)) {
                                ?? tLObject = new TLObject();
                                tLObject.document_id = vwcVar.document.id;
                                tLMethod.attributes.add(tLObject);
                            }
                        }
                    }
                    if (kh9Var.n.isEmpty()) {
                        ArrayList arrayList4 = kh9Var.i;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            twc twcVar = (twc) obj2;
                            String str4 = twcVar.name;
                            if (str4 != null && str4.toLowerCase().contains(lowerCase)) {
                                ?? tLObject2 = new TLObject();
                                tLObject2.backdrop_id = twcVar.backdrop_id;
                                tLMethod.attributes.add(tLObject2);
                            }
                        }
                    }
                    if (kh9Var.o.isEmpty()) {
                        ArrayList arrayList5 = kh9Var.j;
                        int size3 = arrayList5.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            Object obj3 = arrayList5.get(i4);
                            i4++;
                            zwc zwcVar = (zwc) obj3;
                            if (zwcVar.document != null && (str = zwcVar.name) != null && str.toLowerCase().contains(lowerCase)) {
                                ?? tLObject3 = new TLObject();
                                tLObject3.document_id = zwcVar.document.id;
                                tLMethod.attributes.add(tLObject3);
                            }
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        ArrayList arrayList6 = l0b.v(kh9Var.a, false).H;
                        int size4 = arrayList6.size();
                        while (i < size4) {
                            Object obj4 = arrayList6.get(i);
                            i++;
                            fwc fwcVar = (fwc) obj4;
                            String str5 = fwcVar.title;
                            if (str5 != null && str5.toLowerCase().contains(lowerCase)) {
                                tLMethod.gift_ids.add(Long.valueOf(fwcVar.id));
                            }
                        }
                    }
                }
            }
            this.d = ConnectionsManager.getInstance(ugfVar.a).sendRequest(tLMethod, new oka(this, (byte) 18));
        }
    }

    public h01(pre preVar, int i, h01 h01Var, ig3 ig3Var, boolean z) {
        this.b = true;
        this.c = false;
        this.e = preVar;
        this.d = i;
        this.a = z;
        this.f = h01Var;
        this.g = ig3Var;
    }

    public h01(boolean z, int i, String str, String str2, MediaSessionCompat$Token mediaSessionCompat$Token, boolean z2, boolean z3) {
        this.a = z;
        this.d = i;
        this.f = str;
        this.g = str2;
        this.e = mediaSessionCompat$Token;
        this.b = z2;
        this.c = z3;
    }
}
