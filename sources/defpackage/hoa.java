package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class hoa implements Runnable {
    public final byte a = 5;
    public final Object b;
    public final Object c;
    public final Object d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public hoa(uk2 uk2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = uk2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.n = iArr;
        this.h = arrayList;
        this.e = z;
        this.f = user;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hoa.run():void");
    }

    public hoa(s35 s35Var, o35 o35Var, boolean z, int[] iArr, o35 o35Var2, r35[] r35VarArr, o35 o35Var3, Object[] objArr) {
        this.b = s35Var;
        this.c = o35Var;
        this.e = z;
        this.d = iArr;
        this.h = o35Var2;
        this.n = r35VarArr;
        this.f = objArr;
    }

    public hoa(ie7 ie7Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, v8d v8dVar) {
        this.b = ie7Var;
        this.c = tL_error;
        this.d = tLObject;
        this.h = tL_chatInviteImporter;
        this.e = z;
        this.n = user;
        this.f = v8dVar;
    }

    public hoa(wpa wpaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = wpaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public hoa(wpa wpaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, vh7 vh7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = wpaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = vh7Var;
        this.e = z;
        this.f = tLMethod;
    }

    public hoa(c4b c4bVar, TLObject tLObject, TL_account.inputSimStatus inputsimstatus, rx9 rx9Var, TLRPC.TL_error tL_error, boolean z, String str) {
        this.b = c4bVar;
        this.d = tLObject;
        this.h = inputsimstatus;
        this.n = rx9Var;
        this.c = tL_error;
        this.e = z;
        this.f = str;
    }

    public hoa(ybe ybeVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = ybeVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = passwordinputsettings;
    }

    public hoa(File file, ArrayList arrayList, e eVar, rx1 rx1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = rx1Var;
        this.n = document;
        this.e = z;
        this.f = tL_messages_stickerSet;
    }
}
