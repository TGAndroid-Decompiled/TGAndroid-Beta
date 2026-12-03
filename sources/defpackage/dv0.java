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
public final class dv0 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public dv0(b61 b61Var, ly0[] ly0VarArr, int i, TLObject tLObject, String str) {
        this.a = (byte) 12;
        this.c = b61Var;
        this.e = ly0VarArr;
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
                pl.e3(new eu((pw0) obj4, (String) obj, tLObject, tL_error, this.b, (lw0) obj2, (nw0) obj3));
                return;
            case 1:
                pl.e3(new bf(tLObject, this.b, (qd) obj4, (Context) obj, (stb) obj2, (cg5) obj3));
                return;
            case 2:
                pl.e3(new bf((me2) obj4, this.b, tLObject, (ot0) obj, (ArrayList) obj2, (HashSet) obj3, (byte) 5));
                return;
            case 3:
                pl.e3(new eu(tL_error, tLObject, (ArrayList) obj4, this.b, (AtomicInteger) obj, (ArrayList) obj2, (ko1) obj3));
                return;
            case 4:
                pl.e3(new eu((qd) obj4, (k11) obj, tLObject, this.b, (Activity) obj2, (TLRPC.TL_inputGroupCallSlug) obj3, tL_error));
                return;
            case 5:
                String str = LaunchActivity.C1;
                pl.e3(new eu((LaunchActivity) obj4, tLObject, (k11) obj2, tL_error, (ah7) obj3, this.b, (String) obj, (byte) 9));
                return;
            case 6:
                String str2 = LaunchActivity.C1;
                pl.e3(new eu((LaunchActivity) obj4, tL_error, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (pk5) obj3, this.b, (String) obj));
                return;
            case 7:
                String str3 = LaunchActivity.C1;
                pl.e3(new eu((LaunchActivity) obj4, tL_error, tLObject, this.b, (qd) obj2, (pk5) obj3, (String) obj));
                return;
            case 8:
                pl.e3(new eu((m57) obj4, this.b, (ArrayList) obj, (bm6) obj2, tL_error, tLObject, (ah7) obj3));
                return;
            case 9:
                pl.e3(new bf(tLObject, this.b, (TLRPC.PhotoSize) obj4, (TLRPC.PhotoSize) obj, (eu1) obj2, (so5) obj3, (byte) 8));
                return;
            case 10:
                pl.e3(new bf((bo8) obj4, (Integer[]) obj, this.b, tLObject, (ArrayList) obj2, (TLRPC.PollAnswerVoters) obj3, (byte) 9));
                return;
            case 11:
                pl.e3(new bf((b61) obj4, tLObject, (ly0[]) obj, (stb) obj2, this.b, (TLRPC.TL_messages_checkChatInvite) obj3));
                return;
            case 12:
                pl.e3(new ob7((b61) obj4, (ly0[]) obj2, this.b, (TLObject) obj3, (String) obj, (byte) 28));
                return;
            case 13:
                pl.e3(new eu((qd) obj4, tLObject, this.b, (TLRPC.Document) obj, tL_error, this.e, (TLRPC.TL_stickers_addStickerToSet) obj3));
                return;
            default:
                pl.e3(new bf((odb) obj4, tLObject, this.d, (ArrayList) obj2, (boolean[]) obj3, this.b));
                return;
        }
    }

    public dv0(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public dv0(b61 b61Var, ly0[] ly0VarArr, stb stbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = b61Var;
        this.d = ly0VarArr;
        this.e = stbVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    public dv0(odb odbVar, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 14;
        this.c = odbVar;
        this.d = obj;
        this.e = arrayList;
        this.f = zArr;
        this.b = i;
    }

    public dv0(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
    }

    public dv0(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public dv0(LaunchActivity launchActivity, int i, qd qdVar, pk5 pk5Var, String str) {
        this.a = (byte) 7;
        this.c = launchActivity;
        this.b = i;
        this.e = qdVar;
        this.f = pk5Var;
        this.d = str;
    }

    public dv0(LaunchActivity launchActivity, Object obj, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.c = launchActivity;
        this.e = obj;
        this.f = obj2;
        this.b = i;
        this.d = str;
    }
}
