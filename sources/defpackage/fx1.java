package defpackage;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;
public final class fx1 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final int d;
    public final int e;
    public final Object f;
    public final Object h;

    public fx1(ml7 ml7Var, long j, ArrayList arrayList, boolean z, int i, int i2) {
        this.f = ml7Var;
        this.b = j;
        this.h = arrayList;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    @Override
    public final void run() {
        int[] iArr;
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = null;
        Object obj = this.h;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                CharSequence charSequence = (CharSequence) obj;
                int i = ChatActivityEnterView.W7;
                chatActivityEnterView.g0 = null;
                chatActivityEnterView.Q0(true);
                ez1 ez1Var = chatActivityEnterView.F0;
                if (ez1Var != null) {
                    ez1Var.setText("");
                }
                i02 i02Var = chatActivityEnterView.O3;
                if (i02Var != null) {
                    i02Var.v(charSequence, this.c, this.d, this.e, this.b);
                    return;
                }
                return;
            case 1:
                ((ml7) obj2).R0(this.d, this.e, this.b, (ArrayList) obj, this.c);
                return;
            default:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TL_stars.TL_payments_uniqueStarGift;
                int i2 = this.d;
                if (z) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    xi7.s1(i2).k4(tL_payments_uniqueStarGift.users, false);
                    xi7.s1(i2).d4(tL_payments_uniqueStarGift.chats, false);
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    }
                }
                boolean z2 = this.c;
                long j = this.b;
                if (tL_starGiftUnique == null || b18.o(tL_starGiftUnique) != z2 || (z2 && j != 0 && tL_starGiftUnique.getResellAmount(jk.b).b != j)) {
                    int i3 = this.e + 1;
                    if (i3 < b18.b.length) {
                        bm.g3(new ex1(i2, i3, j, str, z2), iArr[i3]);
                        return;
                    }
                }
                if (tL_starGiftUnique != null) {
                    c.D(i2).B().i(tL_starGiftUnique);
                    s5b.v(i2, false).b0(tL_starGiftUnique);
                    ArrayList arrayList = jl9.R;
                    if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                        boolean o = b18.o(tL_starGiftUnique);
                        ArrayList arrayList2 = new ArrayList(arrayList);
                        int size = arrayList2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            WeakReference weakReference = (WeakReference) obj3;
                            al9 al9Var = (al9) weakReference.get();
                            if (al9Var == null) {
                                arrayList.remove(weakReference);
                            } else {
                                ArrayList arrayList3 = al9Var.e;
                                if (al9Var.a == i2 && (al9Var.b.isEmpty() || al9Var.k(tL_starGiftUnique.gift_id))) {
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < arrayList3.size()) {
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i5);
                                            if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                                i5++;
                                            } else if (b18.o(tL_starGiftUnique2)) {
                                                if (!o) {
                                                    al9Var.t(tL_starGiftUnique2);
                                                } else {
                                                    arrayList3.set(i5, tL_starGiftUnique);
                                                    glc glcVar = al9Var.d;
                                                    if (glcVar != null) {
                                                        glcVar.a(Boolean.FALSE);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public fx1(TLObject tLObject, int i, boolean z, long j, int i2, String str) {
        this.f = tLObject;
        this.d = i;
        this.c = z;
        this.b = j;
        this.e = i2;
        this.h = str;
    }

    public fx1(ChatActivityEnterView chatActivityEnterView, CharSequence charSequence, boolean z, int i, int i2, long j) {
        this.f = chatActivityEnterView;
        this.h = charSequence;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = j;
    }
}
