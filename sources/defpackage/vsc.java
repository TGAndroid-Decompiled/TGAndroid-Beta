package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class vsc {
    public final boolean a;
    public boolean d;
    public boolean e;
    public final wsc g;
    public final ArrayList b = new ArrayList();
    public String c = "";
    public int f = -1;

    public vsc(wsc wscVar, boolean z) {
        this.g = wscVar;
        this.a = z;
    }

    public final void a() {
        String replace;
        String str;
        String str2;
        if (!this.d && !this.e) {
            this.d = true;
            wsc wscVar = this.g;
            ys9 ys9Var = wscVar.S1;
            String str3 = this.c;
            ys9Var.getClass();
            TL_stars.getUnlistedStarGifts getunlistedstargifts = new TL_stars.getUnlistedStarGifts();
            getunlistedstargifts.offerable = this.a;
            getunlistedstargifts.offset = str3;
            getunlistedstargifts.limit = 30;
            ArrayList<Long> arrayList = getunlistedstargifts.gift_ids;
            ArrayList arrayList2 = ys9Var.b;
            arrayList.addAll(arrayList2);
            boolean m = ys9Var.m();
            ys9Var.l(getunlistedstargifts.attributes, !m);
            if (!TextUtils.isEmpty(ys9Var.c)) {
                boolean startsWith = ys9Var.c.startsWith("#");
                String str4 = ys9Var.c;
                if (startsWith) {
                    replace = str4.substring(1).replace(",", "");
                } else {
                    replace = str4.replace(",", "");
                }
                if (replace.matches("\\d{1,9}")) {
                    getunlistedstargifts.gift_num = Integer.parseInt(replace);
                } else {
                    String lowerCase = ys9Var.c.toLowerCase();
                    int i = 0;
                    if (!m && ys9Var.l.isEmpty()) {
                        ArrayList arrayList3 = ys9Var.h;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                            if (stargiftattributemodel.document != null && (str2 = stargiftattributemodel.name) != null && str2.toLowerCase().contains(lowerCase)) {
                                TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                                stargiftattributeidmodel.document_id = stargiftattributemodel.document.id;
                                getunlistedstargifts.attributes.add(stargiftattributeidmodel);
                            }
                        }
                    }
                    if (ys9Var.m.isEmpty()) {
                        ArrayList arrayList4 = ys9Var.i;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj2;
                            String str5 = stargiftattributebackdrop.name;
                            if (str5 != null && str5.toLowerCase().contains(lowerCase)) {
                                TL_stars.starGiftAttributeIdBackdrop stargiftattributeidbackdrop = new TL_stars.starGiftAttributeIdBackdrop();
                                stargiftattributeidbackdrop.backdrop_id = stargiftattributebackdrop.backdrop_id;
                                getunlistedstargifts.attributes.add(stargiftattributeidbackdrop);
                            }
                        }
                    }
                    if (ys9Var.n.isEmpty()) {
                        ArrayList arrayList5 = ys9Var.j;
                        int size3 = arrayList5.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            Object obj3 = arrayList5.get(i4);
                            i4++;
                            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj3;
                            if (stargiftattributepattern.document != null && (str = stargiftattributepattern.name) != null && str.toLowerCase().contains(lowerCase)) {
                                TL_stars.starGiftAttributeIdPattern stargiftattributeidpattern = new TL_stars.starGiftAttributeIdPattern();
                                stargiftattributeidpattern.document_id = stargiftattributepattern.document.id;
                                getunlistedstargifts.attributes.add(stargiftattributeidpattern);
                            }
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        ArrayList arrayList6 = afb.v(ys9Var.a, false).H;
                        int size4 = arrayList6.size();
                        while (i < size4) {
                            Object obj4 = arrayList6.get(i);
                            i++;
                            TL_stars.StarGift starGift = (TL_stars.StarGift) obj4;
                            String str6 = starGift.title;
                            if (str6 != null && str6.toLowerCase().contains(lowerCase)) {
                                getunlistedstargifts.gift_ids.add(Long.valueOf(starGift.id));
                            }
                        }
                    }
                }
            }
            this.f = ConnectionsManager.getInstance(wscVar.a).sendRequest(getunlistedstargifts, new u2a(this, (byte) 21));
        }
    }
}
