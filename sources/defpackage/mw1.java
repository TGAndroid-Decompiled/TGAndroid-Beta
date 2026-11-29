package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class mw1 implements hk, b16, cac {
    public final Object a;
    public final boolean b;
    public final kp7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public mw1(zv1 zv1Var, s67 s67Var, jaa jaaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = jaaVar;
        this.b = z;
        this.d = s67Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = zv1Var;
    }

    @Override
    public final void a(String str) {
        boolean z;
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        ru ruVar = (ru) this.f;
        RectF rectF = ProfileActivity.e7;
        ((String[]) this.d)[0] = str;
        if (str != null && ((!str.equals(str2) || str.equals("und")) && ((this.b && !yg9.c0().contains(str)) || ((chat = profileActivity.F2) != null && ((chat.has_link || de2.t0(chat)) && ("uk".equals(str) || "ru".equals(str))))))) {
            z = true;
        } else {
            z = false;
        }
        zArr[0] = z;
        ruVar.run();
    }

    @Override
    public final void i(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((jaa) this.c).m0(this.b, (s67) this.d, (TL_keyboard.KeyboardButtonProto) this.a, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.e, (zv1) this.f);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        o67 o67Var = (o67) this.f;
        int i3 = ChatActivityEnterView.f8;
        chatActivityEnterView.e(document, str, this.e, o67Var, this.b, z, i, i2);
    }

    public mw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, o67 o67Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = o67Var;
        this.b = z;
    }

    public mw1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, ru ruVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = ruVar;
    }
}
