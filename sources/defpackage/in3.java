package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;
public final class in3 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public in3(zp3 zp3Var, df dfVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, q3d q3dVar) {
        this.a = (byte) 0;
        this.c = zp3Var;
        this.d = dfVar;
        this.e = tLObject;
        this.f = user;
        this.h = chat;
        this.b = j;
        this.n = tL_error;
        this.r = q3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.c;
        switch (b) {
            case 0:
                ((zp3) obj7).a4((df) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (q3d) obj);
                return;
            case 1:
                Context context = (Context) obj6;
                krd krdVar = (krd) obj5;
                zs9 zs9Var = new zs9(context, krdVar, this.b, (byte[]) obj4);
                zs9Var.F0((tic) obj7);
                zs9Var.t1 = new us9((Runnable) obj3, (x51) obj2, context, krdVar, (Runnable) obj);
                zs9Var.show();
                return;
            case 2:
                geb gebVar = (geb) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                gebVar.getClass();
                boolean z = false;
                ((f31) obj4).c(false);
                ((df) obj6).dismiss();
                if (((TLObject) obj5) instanceof hoc) {
                    int i = 0;
                    while (i < tL_starGiftUnique.attributes.size()) {
                        if (tL_starGiftUnique.attributes.get(i) instanceof TL_stars.starGiftAttributeOriginalDetails) {
                            tL_starGiftUnique.attributes.remove(i);
                            i--;
                        }
                        i++;
                    }
                    TL_stars.SavedStarGift savedStarGift = gebVar.C2;
                    if (savedStarGift != null) {
                        z = savedStarGift.refunded;
                    }
                    gebVar.o2(tL_starGiftUnique, z, null, null);
                    an.h3(new jbb(gebVar, tL_starGiftUnique, (byte) 9));
                    return;
                } else if (tL_error != null) {
                    if ("BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                        new lib(gebVar.getContext(), gebVar.K0, this.b, 16, null, new jbb(gebVar, charSequence, (byte) 10), 0L).show();
                        return;
                    }
                    gebVar.j().g0(tL_error, false);
                    return;
                } else {
                    return;
                }
            case 3:
                l9e l9eVar = (l9e) obj7;
                vh7 vh7Var = (vh7) obj6;
                q41 q41Var = (q41) obj2;
                l9eVar.getClass();
                TLRPC.Message message = vh7Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = a8e.I0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                l9eVar.getMessagesStorage().d2(q41Var.a, vh7Var.k);
                l9eVar.R.remove(q41Var);
                an.i3((gr8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                return;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (lhe) obj);
                return;
        }
    }

    public in3(geb gebVar, f31 f31Var, df dfVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = gebVar;
        this.f = f31Var;
        this.d = dfVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public in3(l9e l9eVar, vh7 vh7Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, q41 q41Var, gr8 gr8Var, long j) {
        this.a = (byte) 3;
        this.c = l9eVar;
        this.d = vh7Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = q41Var;
        this.r = gr8Var;
        this.b = j;
    }

    public in3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = bArr;
        this.h = obj4;
        this.n = obj5;
        this.r = obj6;
    }
}
