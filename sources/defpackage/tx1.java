package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class tx1 implements vj, q36, xec {
    public final Object a;
    public final boolean b;
    public final ut7 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public tx1(gw1 gw1Var, k97 k97Var, vea veaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = veaVar;
        this.b = z;
        this.d = k97Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = gw1Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        g97 g97Var = (g97) this.f;
        int i3 = ChatActivityEnterView.W7;
        chatActivityEnterView.e(document, str, this.e, g97Var, this.b, z, i, i2);
    }

    @Override
    public final void a(String str) {
        boolean z;
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        ju juVar = (ju) this.f;
        RectF rectF = ProfileActivity.s7;
        ((String[]) this.d)[0] = str;
        if (str != null && ((!str.equals(str2) || str.equals("und")) && ((this.b && !gl9.c0().contains(str)) || ((chat = profileActivity.F2) != null && ((chat.has_link || se2.t0(chat)) && ("uk".equals(str) || "ru".equals(str))))))) {
            z = true;
        } else {
            z = false;
        }
        zArr[0] = z;
        juVar.run();
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((vea) this.c).m0(this.b, (k97) this.d, (TL_keyboard.KeyboardButtonProto) this.a, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.e, (gw1) this.f);
    }

    public tx1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, g97 g97Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = g97Var;
        this.b = z;
    }

    public tx1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, ju juVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = juVar;
    }
}
