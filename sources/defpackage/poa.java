package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_messages_hideChatJoinRequest;
import org.telegram.ui.ActionBar.e;
public final class poa implements Runnable {
    public final byte a = 2;
    public final Object b;
    public final Object c;
    public final Object d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public poa(dl2 dl2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = dl2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.n = iArr;
        this.h = arrayList;
        this.e = z;
        this.f = user;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poa.run():void");
    }

    public poa(x35 x35Var, t35 t35Var, boolean z, int[] iArr, t35 t35Var2, w35[] w35VarArr, t35 t35Var3, Object[] objArr) {
        this.b = x35Var;
        this.c = t35Var;
        this.e = z;
        this.d = iArr;
        this.h = t35Var2;
        this.n = w35VarArr;
        this.f = objArr;
    }

    public poa(qe7 qe7Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest) {
        this.b = qe7Var;
        this.c = tL_error;
        this.d = tLObject;
        this.h = tL_chatInviteImporter;
        this.e = z;
        this.n = user;
        this.f = tLMethod_messages_hideChatJoinRequest;
    }

    public poa(eqa eqaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = eqaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public poa(eqa eqaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, fi7 fi7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = eqaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = fi7Var;
        this.e = z;
        this.f = tLMethod;
    }

    public poa(k4b k4bVar, TLObject tLObject, TL_account.inputSimStatus inputsimstatus, fz9 fz9Var, TLRPC.TL_error tL_error, boolean z, String str) {
        this.b = k4bVar;
        this.d = tLObject;
        this.h = inputsimstatus;
        this.n = fz9Var;
        this.c = tL_error;
        this.e = z;
        this.f = str;
    }

    public poa(usc uscVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = uscVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = passwordinputsettings;
    }

    public poa(File file, ArrayList arrayList, e eVar, yx1 yx1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = yx1Var;
        this.n = document;
        this.e = z;
        this.f = tL_messages_stickerSet;
    }
}
