package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.p;
public final class kf7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public kf7(f98 f98Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 27;
        this.b = f98Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf7.a():void");
    }

    private final void b() {
        int i;
        int i2;
        f38 f38Var = (f38) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TL_account.verifyPhone verifyphone = (TL_account.verifyPhone) this.d;
        int i3 = f38Var.M;
        j38 j38Var = f38Var.R;
        j38Var.A1();
        f38Var.K = false;
        if (tL_error == null) {
            f38Var.r();
            f38Var.q();
            j38Var.C1.c(j38Var.F, (String) j38Var.t1.get("phone"), null, null, null, null, null, null, null, null, new a28(j38Var, (byte) 6), null);
            return;
        }
        f38Var.L = tL_error.text;
        if ((i3 == 3 && ((i2 = f38Var.N) == 4 || i2 == 2)) || ((i3 == 2 && ((i = f38Var.N) == 4 || i == 3)) || (i3 == 4 && f38Var.N == 2))) {
            f38Var.p();
        }
        if (i3 == 2) {
            hm.y3(true);
            op7.e().a(f38Var, op7.j4);
        } else if (i3 == 3) {
            hm.x3(true);
            op7.e().a(f38Var, op7.k4);
        }
        f38Var.J = true;
        if (i3 != 3) {
            jk.c0(j38.m0(j38Var), tL_error, j38Var, verifyphone, new Object[0]);
        }
        j38Var.Q1(true, false);
        if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                f38Var.c(true);
                j38Var.N1(null, 0, true);
                return;
            }
            return;
        }
        int i4 = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = f38Var.d;
            if (i4 < editTextBoldCursorArr.length) {
                editTextBoldCursorArr[i4].setText("");
                i4++;
            } else {
                editTextBoldCursorArr[0].requestFocus();
                return;
            }
        }
    }

    private final void c() {
        p pVar = (p) this.b;
        pVar.getClass();
        pVar.F0 = (TLRPC.TL_payments_validatedRequestedInfo) this.c;
        ((vn7) this.d).run();
        pVar.J0(false);
        pVar.N0(true, false);
    }

    private final void d() {
        ((p) this.b).m0((TL_account.Password) this.c, (byte[]) this.d);
    }

    private final void e() {
        ((p) this.b).u0((TLRPC.TL_error) this.c, (TLRPC.TL_payments_sendPaymentForm) this.d);
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf7.f():void");
    }

    private final void g() {
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        m8b m8bVar = (m8b) this.b;
        TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.c;
        rfc rfcVar = (rfc) this.d;
        for (int i = 0; i < m8bVar.i.size(); i++) {
            s67 s67Var = (s67) m8bVar.i.get(i);
            if (s67Var != null && (storyItem = s67Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem2.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                rfcVar.a(document2);
                return;
            }
        }
        rfcVar.a(null);
    }

    private final void h() {
        r88 r88Var = (r88) this.b;
        f73 f73Var = (f73) this.c;
        x88 x88Var = r88Var.x;
        jk.P(x88Var.getContext(), null, f73Var, new w68(r88Var, (TL_stories.StoryItem) this.d, f73Var, (byte) 1));
        r88 r88Var2 = x88Var.j1;
        if (r88Var2 != null) {
            r88Var2.a();
        }
    }

    private final void i() {
        f98 f98Var = (f98) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        if (tL_error == null) {
            f98Var.r1 = (TLRPC.TL_chatInviteExported) tLObject;
            TLRPC.ChatFull O0 = ye7.t1(f98Var.a).O0(f98Var.p1);
            if (O0 != null) {
                O0.exported_invite = f98Var.r1;
            }
            f98Var.o1.setLink(f98Var.r1.link);
        }
        f98Var.q1 = false;
    }

    private final void j() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        hc8 hc8Var = (hc8) this.d;
        Drawable[] drawableArr = PhotoViewer.e9;
        photoViewer.B4.f0((Bitmap) this.c);
        photoViewer.s5.setUndoCutState(true);
        photoViewer.k2(true, true);
        hm.r(hc8Var);
        hm.d3(hc8Var, 800L);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf7.run():void");
    }

    public kf7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public kf7(Object obj, Object obj2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = arrayList;
    }
}
