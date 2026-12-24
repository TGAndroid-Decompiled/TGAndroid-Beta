package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ny1 implements cl, hc6, jsc {
    public final Object a;
    public final boolean b;
    public final f38 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ny1(yx1 yx1Var, fi7 fi7Var, eqa eqaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = eqaVar;
        this.b = z;
        this.d = fi7Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = yx1Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        bi7 bi7Var = (bi7) this.f;
        float f = ChatActivityEnterView.s9;
        chatActivityEnterView.e(document, str, this.e, bi7Var, this.b, z, i, i2);
    }

    @Override
    public final void a(String str) {
        boolean z;
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        rv rvVar = (rv) this.f;
        RectF rectF = ProfileActivity.o7;
        ((String[]) this.d)[0] = str;
        if (str != null && ((!str.equals(str2) || str.equals("und")) && ((this.b && !rv9.j0().contains(str)) || ((chat = profileActivity.I2) != null && ((chat.has_link || hh2.t0(chat)) && ("uk".equals(str) || "ru".equals(str))))))) {
            z = true;
        } else {
            z = false;
        }
        zArr[0] = z;
        rvVar.run();
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((eqa) this.c).m0(this.b, (fi7) this.d, (TL_keyboard.KeyboardButtonProto) this.a, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.e, (yx1) this.f);
    }

    public ny1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, bi7 bi7Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = bi7Var;
        this.b = z;
    }

    public ny1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, rv rvVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = rvVar;
    }
}
