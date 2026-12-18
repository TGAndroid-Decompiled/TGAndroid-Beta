package defpackage;

import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class qy1 implements ck, za6, cqc {
    public final Object a;
    public final boolean b;
    public final r18 c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qy1(zw1 zw1Var, ug7 ug7Var, noa noaVar, TL_keyboard.KeyboardButtonProto keyboardButtonProto, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.c = noaVar;
        this.b = z;
        this.d = ug7Var;
        this.a = keyboardButtonProto;
        this.e = twoStepVerificationActivity;
        this.f = zw1Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        String str = (String) this.a;
        qg7 qg7Var = (qg7) this.f;
        float f = ChatActivityEnterView.j9;
        chatActivityEnterView.e(document, str, this.e, qg7Var, this.b, z, i, i2);
    }

    @Override
    public final void a(String str) {
        boolean z;
        TLRPC.Chat chat;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean[] zArr = (boolean[]) this.e;
        String str2 = (String) this.a;
        ru ruVar = (ru) this.f;
        RectF rectF = ProfileActivity.v7;
        ((String[]) this.d)[0] = str;
        if (str != null && ((!str.equals(str2) || str.equals("und")) && ((this.b && !au9.j0().contains(str)) || ((chat = profileActivity.I2) != null && ((chat.has_link || dg2.t0(chat)) && ("uk".equals(str) || "ru".equals(str))))))) {
            z = true;
        } else {
            z = false;
        }
        zArr[0] = z;
        ruVar.run();
    }

    @Override
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((noa) this.c).m0(this.b, (ug7) this.d, (TL_keyboard.KeyboardButtonProto) this.a, tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.e, (zw1) this.f);
    }

    public qy1(ChatActivityEnterView chatActivityEnterView, TLRPC.Document document, String str, Object obj, qg7 qg7Var, boolean z) {
        this.c = chatActivityEnterView;
        this.d = document;
        this.a = str;
        this.e = obj;
        this.f = qg7Var;
        this.b = z;
    }

    public qy1(ProfileActivity profileActivity, String[] strArr, boolean[] zArr, String str, boolean z, ru ruVar) {
        this.c = profileActivity;
        this.d = strArr;
        this.e = zArr;
        this.a = str;
        this.b = z;
        this.f = ruVar;
    }
}
