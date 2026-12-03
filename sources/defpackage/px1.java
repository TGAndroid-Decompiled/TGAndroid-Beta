package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class px1 implements pj, c36, bdc {
    public final Object a;
    public final boolean b;
    public final as7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public px1(cw1 cw1Var, u87 u87Var, dda ddaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = ddaVar;
        this.b = z;
        this.d = u87Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = cw1Var;
    }

    @Override
    public final void a(String str) {
        boolean z;
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        eu euVar = (eu) this.f;
        RectF rectF = ProfileActivity.a7;
        ((String[]) this.d)[0] = str;
        if (str != null && ((!str.equals(str2) || str.equals("und")) && ((this.b && !pj9.c0().contains(str)) || ((chat = profileActivity.F2) != null && ((chat.has_link || oe2.t0(chat)) && ("uk".equals(str) || "ru".equals(str))))))) {
            z = true;
        } else {
            z = false;
        }
        zArr[0] = z;
        euVar.run();
    }

    @Override
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((dda) this.c).m0(this.b, (u87) this.d, (TL_keyboard.KeyboardButtonProto) this.a, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.e, (cw1) this.f);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        q87 q87Var = (q87) this.f;
        int i3 = ChatActivityEnterView.Y7;
        chatActivityEnterView.e(document, str, this.e, q87Var, this.b, z, i, i2);
    }

    public px1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, q87 q87Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = q87Var;
        this.b = z;
    }

    public px1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, eu euVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = euVar;
    }
}
