package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.ui.ProfileActivity;
public final class i69 implements kyc {
    public final byte a;
    public final ProfileActivity b;

    public i69(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void a(Object obj) {
        String r;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                RectF rectF = ProfileActivity.o7;
                TL_agent.agentProvider d = profileActivity.getMessagesController().D0().d(str);
                TLRPC.User a2 = profileActivity.getMessagesController().a2(Long.valueOf(profileActivity.h1));
                if (d != null) {
                    str = d.title;
                }
                if (a2 != null && uwc.p(a2) != null) {
                    r = "@" + uwc.p(a2);
                } else {
                    r = uwc.r(a2);
                }
                d61.b0(profileActivity).L(2131623990, xo6.a0(null, null, 2131754267, str), xo6.a0(null, null, 2131754266, r), xo6.M0(2131754262, null), new fj6(profileActivity, (byte) 7)).j();
                return;
            case 1:
                View view = (View) obj;
                RectF rectF2 = ProfileActivity.o7;
                if (view instanceof m5c) {
                    m5c m5cVar = (m5c) view;
                    m5cVar.a.setLoading(profileActivity.x5);
                    m5cVar.b.setLoading(profileActivity.x5);
                    return;
                }
                return;
            case 2:
                RectF rectF3 = ProfileActivity.o7;
                profileActivity.S2((Boolean) obj);
                return;
            case 3:
                View view2 = (View) obj;
                RectF rectF4 = ProfileActivity.o7;
                if (view2 instanceof xr5) {
                    ((xr5) view2).setTextColor(l8c.u0(l8c.F6, profileActivity.D0));
                } else if (view2 instanceof m5c) {
                    ((m5c) view2).updateColors();
                } else if (view2 instanceof c5c) {
                    ((c5c) view2).updateColors();
                } else if (view2 instanceof s1) {
                    ((s1) view2).updateColors();
                } else if (view2 instanceof u48) {
                    ((u48) view2).getCheckBox().invalidate();
                } else if (view2 instanceof ac9) {
                    ac9 ac9Var = (ac9) view2;
                    un2 un2Var = ac9Var.r;
                    int M = cn.M(8.0f);
                    int i = l8c.i6;
                    h8c h8cVar = ac9Var.a;
                    int q1 = l8c.q1(0.1f, l8c.u0(i, h8cVar));
                    int q12 = l8c.q1(0.22f, l8c.u0(i, h8cVar));
                    un2Var.setBackground(l8c.h0(M, M, M, M, q1, q12, q12));
                    un2Var.setTextColor(l8c.u0(i, h8cVar));
                } else if (view2 instanceof fa9) {
                    ((fa9) view2).updateColors();
                }
                e99 e99Var = profileActivity.d;
                profileActivity.a.getClass();
                e99Var.d(RecyclerView.U(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF5 = ProfileActivity.o7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new o54(profileActivity, profileActivity.getParentActivity(), profileActivity.D0, arrayList));
                return;
        }
    }
}
