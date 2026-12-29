package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class j00 implements nbf {
    public final byte a;
    public final long b;
    public final Object c;

    public j00(mk7 mk7Var, long j, lr0 lr0Var) {
        this.a = (byte) 4;
        this.c = mk7Var;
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
                t00 t00Var = (t00) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = t00Var.e2;
                t00Var.U1.setLoading(false);
                t00Var.t2 = false;
                if (bool != null) {
                    if (j > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    k41 k41Var = new k41(t00Var.getContext(), t00Var.K0);
                    k41Var.a.setImageResource(2131231123);
                    if (z) {
                        i = 2131750187;
                    } else {
                        i = 2131750186;
                    }
                    String M0 = fj6.M0(i, null);
                    TextView textView = k41Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(nm.o());
                    String a0 = fj6.a0(null, null, 2131750222, Integer.valueOf(t00Var.f2.d.gifts_per_round));
                    TextView textView2 = k41Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    t00Var.Y0();
                    o41.f(frameLayout, k41Var, 2750).j();
                    h7b.v(t00Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    t00Var.Y0();
                    new v41(frameLayout, t00Var.K0).Q(2131624012, 36, fj6.a0(null, null, 2131743293, str)).j();
                    return;
                }
                return;
            case 1:
                e eVar = (e) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    if (TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                        dr2.d(2, -j, eVar);
                        return;
                    } else {
                        v41.b0(eVar).g0(tL_error, false);
                        return;
                    }
                }
                dr2.d(1, -j, eVar);
                return;
            case 2:
                h15 h15Var = (h15) obj3;
                hid hidVar = (hid) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = h15Var.e;
                if (hidVar != null) {
                    h15Var.getMessagesController().o4(hidVar.users, false);
                    h15Var.getMessagesController().h4(hidVar.chats, false);
                    Boolean bool2 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool2)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        h15Var.j(j2, new i3f(h15Var, j2, hidVar, (byte) 3));
                        return;
                    }
                    h15Var.f(j2, hidVar);
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.I1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    nm.h3(new og2(launchActivity, l, this.b, (byte) 28));
                    return;
                }
                return;
            default:
                mk7 mk7Var = (mk7) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (((TLEnumObject) obj) != null) {
                    mk7Var.h3(0, j, true);
                    return;
                }
                return;
        }
    }

    public j00(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
