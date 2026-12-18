package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class bw0 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public bw0(f71 f71Var, jz0[] jz0VarArr, int i, TLObject tLObject, String str) {
        this.a = (byte) 12;
        this.c = f71Var;
        this.e = jz0VarArr;
        this.b = i;
        this.f = tLObject;
        this.d = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.f;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                cm.f3(new ru((nx0) obj4, (String) obj, tLObject, tL_error, this.b, (ix0) obj2, (kx0) obj3));
                return;
            case 1:
                cm.f3(new pf(tLObject, this.b, (ee) obj4, (Context) obj, (f6c) obj2, (mn5) obj3));
                return;
            case 2:
                cm.f3(new pf((bg2) obj4, this.b, tLObject, (mu0) obj, (ArrayList) obj2, (HashSet) obj3, (byte) 5));
                return;
            case 3:
                cm.f3(new ru(tL_error, tLObject, (ArrayList) obj4, this.b, (AtomicInteger) obj, (ArrayList) obj2, (hq1) obj3));
                return;
            case 4:
                cm.f3(new ru((ee) obj4, (k21) obj, tLObject, this.b, (Activity) obj2, (TLRPC.TL_inputGroupCallSlug) obj3, tL_error));
                return;
            case 5:
                String str = LaunchActivity.G1;
                cm.f3(new ru((LaunchActivity) obj4, tLObject, (k21) obj2, tL_error, (ep7) obj3, this.b, (String) obj, (byte) 9));
                return;
            case 6:
                String str2 = LaunchActivity.G1;
                cm.f3(new ru((LaunchActivity) obj4, tL_error, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (xb6) obj3, this.b, (String) obj));
                return;
            case 7:
                String str3 = LaunchActivity.G1;
                cm.f3(new ru((LaunchActivity) obj4, tL_error, tLObject, this.b, (ee) obj2, (xb6) obj3, (String) obj));
                return;
            case 8:
                cm.f3(new ru((ld7) obj4, this.b, (ArrayList) obj, (cu6) obj2, tL_error, tLObject, (ep7) obj3));
                return;
            case 9:
                cm.f3(new pf(tLObject, this.b, (TLRPC.PhotoSize) obj4, (TLRPC.PhotoSize) obj, (av1) obj2, (aw5) obj3, (byte) 8));
                return;
            case 10:
                cm.f3(new pf((jy8) obj4, (Integer[]) obj, this.b, tLObject, (ArrayList) obj2, (TLRPC.PollAnswerVoters) obj3, (byte) 9));
                return;
            case 11:
                cm.f3(new pf((f71) obj4, tLObject, (jz0[]) obj, (f6c) obj2, this.b, (TLRPC.TL_messages_checkChatInvite) obj3));
                return;
            case 12:
                cm.f3(new tj7((f71) obj4, (jz0[]) obj2, this.b, (TLObject) obj3, (String) obj, (byte) 28));
                return;
            case 13:
                cm.f3(new ru((ee) obj4, tLObject, this.b, (TLRPC.Document) obj, tL_error, this.e, (TLRPC.TL_stickers_addStickerToSet) obj3));
                return;
            default:
                cm.f3(new pf((spb) obj4, tLObject, this.d, (ArrayList) obj2, (boolean[]) obj3, this.b));
                return;
        }
    }

    public bw0(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public bw0(f71 f71Var, jz0[] jz0VarArr, f6c f6cVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = f71Var;
        this.d = jz0VarArr;
        this.e = f6cVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    public bw0(spb spbVar, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 14;
        this.c = spbVar;
        this.d = obj;
        this.e = arrayList;
        this.f = zArr;
        this.b = i;
    }

    public bw0(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
    }

    public bw0(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public bw0(LaunchActivity launchActivity, int i, ee eeVar, xb6 xb6Var, String str) {
        this.a = (byte) 7;
        this.c = launchActivity;
        this.b = i;
        this.e = eeVar;
        this.f = xb6Var;
        this.d = str;
    }

    public bw0(LaunchActivity launchActivity, Object obj, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.c = launchActivity;
        this.e = obj;
        this.f = obj2;
        this.b = i;
        this.d = str;
    }
}
