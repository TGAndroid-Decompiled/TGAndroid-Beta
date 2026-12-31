package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class f00 implements rjf {
    public final byte a;
    public final long b;
    public final Object c;

    public f00(gg7 gg7Var, long j, dr0 dr0Var) {
        this.a = (byte) 4;
        this.c = gg7Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        int i;
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                p00 p00Var = (p00) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = p00Var.e2;
                p00Var.U1.setLoading(false);
                p00Var.t2 = false;
                if (bool != null) {
                    if (j > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    y31 y31Var = new y31(p00Var.getContext(), p00Var.K0);
                    y31Var.a.setImageResource(2131231123);
                    if (z) {
                        i = 2131750187;
                    } else {
                        i = 2131750186;
                    }
                    String M0 = rf6.M0(i, null);
                    TextView textView = y31Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(pm.o());
                    String a0 = rf6.a0(null, null, 2131750222, Integer.valueOf(p00Var.f2.d.gifts_per_round));
                    TextView textView2 = y31Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    p00Var.Y0();
                    c41.f(frameLayout, y31Var, 2750).j();
                    l0b.v(p00Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    p00Var.Y0();
                    new j41(frameLayout, p00Var.K0).Q(2131624012, 36, rf6.a0(null, null, 2131743291, str)).j();
                    return;
                }
                return;
            case 1:
                e eVar = (e) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                jxb jxbVar = (jxb) obj2;
                if (jxbVar != null) {
                    if (TextUtils.equals("COMMUNITY_REQUEST_CREATED", jxbVar.text)) {
                        qoh.d(2, -j, eVar);
                        return;
                    } else {
                        j41.b0(eVar).f0(jxbVar, false);
                        return;
                    }
                }
                qoh.d(1, -j, eVar);
                return;
            case 2:
                ry4 ry4Var = (ry4) obj3;
                zqd zqdVar = (zqd) obj;
                jxb jxbVar2 = (jxb) obj2;
                LongSparseArray longSparseArray = ry4Var.e;
                if (zqdVar != null) {
                    ry4Var.getMessagesController().o4(zqdVar.users, false);
                    ry4Var.getMessagesController().h4(zqdVar.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        ry4Var.j(j2, new qbf(ry4Var, j2, zqdVar, (byte) 3));
                        return;
                    }
                    ry4Var.f(j2, zqdVar);
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.I1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    pm.h3(new bf2(launchActivity, l, this.b, (byte) 28));
                    return;
                }
                return;
            default:
                gg7 gg7Var = (gg7) obj3;
                jxb jxbVar3 = (jxb) obj2;
                if (((TLEnumObject) obj) != null) {
                    gg7Var.h3(0, j, true);
                    return;
                }
                return;
        }
    }

    public f00(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
