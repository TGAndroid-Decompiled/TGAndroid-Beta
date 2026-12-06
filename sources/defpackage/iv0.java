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
public final class iv0 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public iv0(g61 g61Var, qy0[] qy0VarArr, int i, TLObject tLObject, String str) {
        this.a = (byte) 12;
        this.c = g61Var;
        this.e = qy0VarArr;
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
                ul.e3(new ju((uw0) obj4, (String) obj, tLObject, tL_error, this.b, (qw0) obj2, (sw0) obj3));
                return;
            case 1:
                ul.e3(new hf(tLObject, this.b, (wd) obj4, (Context) obj, (nvb) obj2, (pg5) obj3));
                return;
            case 2:
                ul.e3(new hf((qe2) obj4, this.b, tLObject, (tt0) obj, (ArrayList) obj2, (HashSet) obj3, (byte) 5));
                return;
            case 3:
                ul.e3(new ju(tL_error, tLObject, (ArrayList) obj4, this.b, (AtomicInteger) obj, (ArrayList) obj2, (to1) obj3));
                return;
            case 4:
                ul.e3(new ju((wd) obj4, (p11) obj, tLObject, this.b, (Activity) obj2, (TLRPC.TL_inputGroupCallSlug) obj3, tL_error));
                return;
            case 5:
                String str = LaunchActivity.C1;
                ul.e3(new ju((LaunchActivity) obj4, tLObject, (p11) obj2, tL_error, (qh7) obj3, this.b, (String) obj, (byte) 9));
                return;
            case 6:
                String str2 = LaunchActivity.C1;
                ul.e3(new ju((LaunchActivity) obj4, tL_error, tLObject, (TLRPC.TL_inputInvoiceSlug) obj2, (uh5) obj3, this.b, (String) obj));
                return;
            case 7:
                String str3 = LaunchActivity.C1;
                ul.e3(new ju((LaunchActivity) obj4, tL_error, tLObject, this.b, (wd) obj2, (uh5) obj3, (String) obj));
                return;
            case 8:
                ul.e3(new ju((c67) obj4, this.b, (ArrayList) obj, (qm6) obj2, tL_error, tLObject, (qh7) obj3));
                return;
            case 9:
                ul.e3(new hf(tLObject, this.b, (TLRPC.PhotoSize) obj4, (TLRPC.PhotoSize) obj, (iu1) obj2, (fp5) obj3, (byte) 8));
                return;
            case 10:
                ul.e3(new hf((rp8) obj4, (Integer[]) obj, this.b, tLObject, (ArrayList) obj2, (TLRPC.PollAnswerVoters) obj3, (byte) 9));
                return;
            case 11:
                ul.e3(new hf((g61) obj4, tLObject, (qy0[]) obj, (nvb) obj2, this.b, (TLRPC.TL_messages_checkChatInvite) obj3));
                return;
            case 12:
                ul.e3(new hc7((g61) obj4, (qy0[]) obj2, this.b, (TLObject) obj3, (String) obj, (byte) 28));
                return;
            case 13:
                ul.e3(new ju((wd) obj4, tLObject, this.b, (TLRPC.Document) obj, tL_error, this.e, (TLRPC.TL_stickers_addStickerToSet) obj3));
                return;
            default:
                ul.e3(new hf((mfb) obj4, tLObject, this.d, (ArrayList) obj2, (boolean[]) obj3, this.b));
                return;
        }
    }

    public iv0(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public iv0(g61 g61Var, qy0[] qy0VarArr, nvb nvbVar, int i, TLRPC.TL_messages_checkChatInvite tL_messages_checkChatInvite) {
        this.a = (byte) 11;
        this.c = g61Var;
        this.d = qy0VarArr;
        this.e = nvbVar;
        this.b = i;
        this.f = tL_messages_checkChatInvite;
    }

    public iv0(mfb mfbVar, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 14;
        this.c = mfbVar;
        this.d = obj;
        this.e = arrayList;
        this.f = zArr;
        this.b = i;
    }

    public iv0(KeyEvent.Callback callback, Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = obj3;
    }

    public iv0(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public iv0(LaunchActivity launchActivity, int i, wd wdVar, uh5 uh5Var, String str) {
        this.a = (byte) 7;
        this.c = launchActivity;
        this.b = i;
        this.e = wdVar;
        this.f = uh5Var;
        this.d = str;
    }

    public iv0(LaunchActivity launchActivity, Object obj, Object obj2, int i, String str, byte b) {
        this.a = b;
        this.c = launchActivity;
        this.e = obj;
        this.f = obj2;
        this.b = i;
        this.d = str;
    }
}
