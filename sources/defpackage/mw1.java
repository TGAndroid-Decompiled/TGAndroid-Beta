package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class mw1 implements ok, d66, y5f {
    public final Object a;
    public final boolean b;
    public final ax7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public mw1(yv1 yv1Var, dc7 dc7Var, oha ohaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = ohaVar;
        this.b = z;
        this.d = dc7Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = yv1Var;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        yb7 yb7Var = (yb7) this.f;
        float f = ChatActivityEnterView.s9;
        chatActivityEnterView.d(document, str, this.e, yb7Var, this.b, z, i, i2);
    }

    @Override
    public final void a(String str) {
        boolean z;
        bxb bxbVar;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        bv bvVar = (bv) this.f;
        RectF rectF = ProfileActivity.o7;
        ((String[]) this.d)[0] = str;
        if (str != null && ((!str.equals(str2) || str.equals("und")) && ((this.b && !zn9.k0().contains(str)) || ((bxbVar = profileActivity.I2) != null && ((bxbVar.has_link || qe2.t0(bxbVar)) && ("uk".equals(str) || "ru".equals(str))))))) {
            z = true;
        } else {
            z = false;
        }
        zArr[0] = z;
        bvVar.run();
    }

    @Override
    public final void f(p5c p5cVar) {
        ((oha) this.c).m0(this.b, (dc7) this.d, (TL_keyboard.KeyboardButtonProto) this.a, p5cVar, (TwoStepVerificationActivity) this.e, (yv1) this.f);
    }

    public mw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, yb7 yb7Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = yb7Var;
        this.b = z;
    }

    public mw1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, bv bvVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = bvVar;
    }
}
