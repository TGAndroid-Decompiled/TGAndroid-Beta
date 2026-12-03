package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ox1 implements oj, a36, adc {
    public final Object a;
    public final boolean b;
    public final zr7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ox1(bw1 bw1Var, s87 s87Var, cda cdaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = cdaVar;
        this.b = z;
        this.d = s87Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = bw1Var;
    }

    @Override
    public final void a(String str) {
        boolean z;
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        du duVar = (du) this.f;
        RectF rectF = ProfileActivity.Z6;
        ((String[]) this.d)[0] = str;
        if (str != null && ((!str.equals(str2) || str.equals("und")) && ((this.b && !oj9.c0().contains(str)) || ((chat = profileActivity.F2) != null && ((chat.has_link || ne2.t0(chat)) && ("uk".equals(str) || "ru".equals(str))))))) {
            z = true;
        } else {
            z = false;
        }
        zArr[0] = z;
        duVar.run();
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((cda) this.c).m0(this.b, (s87) this.d, (TL_keyboard.KeyboardButtonProto) this.a, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.e, (bw1) this.f);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        o87 o87Var = (o87) this.f;
        int i3 = ChatActivityEnterView.Y7;
        chatActivityEnterView.e(document, str, this.e, o87Var, this.b, z, i, i2);
    }

    public ox1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, o87 o87Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = o87Var;
        this.b = z;
    }

    public ox1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, du duVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = duVar;
    }
}
