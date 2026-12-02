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
public final class cv0 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public cv0(a61 a61Var, ky0[] ky0VarArr, int i, TLObject tLObject, String str) {
        this.a = (byte) 12;
        this.c = a61Var;
        this.e = ky0VarArr;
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
                ol.d3(new du((ow0) obj4, (String) obj, tLObject, tL_error, this.b, (kw0) obj2, (mw0) obj3));
                return;
            case 1:
                ol.d3(new af(tLObject, this.b, (pd) obj4, (Context) obj, (stb) obj2, (bg5) obj3));
                return;
            case 2:
                ol.d3(new af((le2) obj4, this.b, tLObject, (nt0) obj, (ArrayList) obj2, (HashSet) obj3, (byte) 5));
                return;
            case 3:
                ol.d3(new du(tL_error, tLObject, (ArrayList) obj4, this.b, (AtomicInteger) obj, (ArrayList) obj2, (po1) obj3));
                return;
            case 4:
                ol.d3(new du((pd) obj4, (j11) obj, tLObject, this.b, (Activity) obj2, (TLRPC.TL_inputGroupCallSlug) obj3, tL_error));
                return;
            case 5:
                String str = LaunchActivity.C1;
                ol.d3(new du((LaunchActivity) obj4, tLObject, (j11) obj2, tL_error, (zg7) obj3, this.b, (String) obj, (byte) 9));
                return;
            case 6:
                String str2 = LaunchActivity.C1;
                ol.d3(new du((LaunchActivity) obj4, tL_error, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (ok5) obj3, this.b, (String) obj));
                return;
            case 7:
                String str3 = LaunchActivity.C1;
                ol.d3(new du((LaunchActivity) obj4, tL_error, tLObject, this.b, (pd) obj2, (ok5) obj3, (String) obj));
                return;
            case 8:
                ol.d3(new du((l57) obj4, this.b, (ArrayList) obj, (am6) obj2, tL_error, tLObject, (zg7) obj3));
                return;
            case 9:
                ol.d3(new af(tLObject, this.b, (TLRPC.PhotoSize) obj4, (TLRPC.PhotoSize) obj, (du1) obj2, (ro5) obj3, (byte) 8));
                return;
            case 10:
                ol.d3(new af((bo8) obj4, (Integer[]) obj, this.b, tLObject, (ArrayList) obj2, (TLRPC.PollAnswerVoters) obj3, (byte) 9));
                return;
            case 11:
                ol.d3(new af((a61) obj4, tLObject, (ky0[]) obj, (stb) obj2, this.b, (TLRPC.TL_messages_checkChatInvite) obj3));
                return;
            case 12:
                ol.d3(new ob7((a61) obj4, (ky0[]) obj2, this.b, (TLObject) obj3, (String) obj, (byte) 28));
                return;
            case 13:
                ol.d3(new du((pd) obj4, tLObject, this.b, (TLRPC.Document) obj, tL_error, this.e, (TLRPC.TL_stickers_addStickerToSet) obj3));
                return;
            default:
                ol.d3(new af((odb) obj4, tLObject, this.d, (ArrayList) obj2, (boolean[]) obj3, this.b));
                return;
        }
    }

    public cv0(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public cv0(a61 a61Var, ky0[] ky0VarArr, stb stbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = a61Var;
        this.d = ky0VarArr;
        this.e = stbVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    public cv0(odb odbVar, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 14;
        this.c = odbVar;
        this.d = obj;
        this.e = arrayList;
        this.f = zArr;
        this.b = i;
    }

    public cv0(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
    }

    public cv0(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public cv0(LaunchActivity launchActivity, int i, pd pdVar, ok5 ok5Var, String str) {
        this.a = (byte) 7;
        this.c = launchActivity;
        this.b = i;
        this.e = pdVar;
        this.f = ok5Var;
        this.d = str;
    }

    public cv0(LaunchActivity launchActivity, Object obj, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.c = launchActivity;
        this.e = obj;
        this.f = obj2;
        this.b = i;
        this.d = str;
    }
}
