package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class pw1 implements gj, g06, s9c {
    public final Object a;
    public final boolean b;
    public final ap7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pw1(cv1 cv1Var, y57 y57Var, eaa eaaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = eaaVar;
        this.b = z;
        this.d = y57Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = cv1Var;
    }

    @Override
    public final void a(String str) {
        boolean z;
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        rt rtVar = (rt) this.f;
        RectF rectF = ProfileActivity.Z6;
        ((String[]) this.d)[0] = str;
        if (str != null && ((!str.equals(str2) || str.equals("und")) && ((this.b && !og9.a0().contains(str)) || ((chat = profileActivity.F2) != null && ((chat.has_link || fd2.t0(chat)) && ("uk".equals(str) || "ru".equals(str))))))) {
            z = true;
        } else {
            z = false;
        }
        zArr[0] = z;
        rtVar.run();
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((eaa) this.c).m0(this.b, (y57) this.d, (TL_keyboard.KeyboardButtonProto) this.a, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.e, (cv1) this.f);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        u57 u57Var = (u57) this.f;
        int i3 = ChatActivityEnterView.X7;
        chatActivityEnterView.e(document, str, this.e, u57Var, this.b, z, i, i2);
    }

    public pw1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, u57 u57Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = u57Var;
        this.b = z;
    }

    public pw1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, rt rtVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = rtVar;
    }
}
