package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class bx1 implements gj, g26, bcc {
    public final Object a;
    public final boolean b;
    public final gr7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public bx1(ov1 ov1Var, z77 z77Var, kca kcaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = kcaVar;
        this.b = z;
        this.d = z77Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = ov1Var;
    }

    @Override
    public final void a(String str) {
        boolean z;
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        qt qtVar = (qt) this.f;
        RectF rectF = ProfileActivity.Z6;
        ((String[]) this.d)[0] = str;
        if (str != null && ((!str.equals(str2) || str.equals("und")) && ((this.b && !wi9.b0().contains(str)) || ((chat = profileActivity.F2) != null && ((chat.has_link || ae2.t0(chat)) && ("uk".equals(str) || "ru".equals(str))))))) {
            z = true;
        } else {
            z = false;
        }
        zArr[0] = z;
        qtVar.run();
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((kca) this.c).m0(this.b, (z77) this.d, (TL_keyboard.KeyboardButtonProto) this.a, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.e, (ov1) this.f);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        v77 v77Var = (v77) this.f;
        int i3 = ChatActivityEnterView.X7;
        chatActivityEnterView.e(document, str, this.e, v77Var, this.b, z, i, i2);
    }

    public bx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = v77Var;
        this.b = z;
    }

    public bx1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, qt qtVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = qtVar;
    }
}
