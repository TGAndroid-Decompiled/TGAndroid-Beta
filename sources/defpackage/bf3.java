package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.Choreographer;
import android.widget.ImageView;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.EglBase;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;
public final class bf3 implements Runnable {
    public final byte a;
    public final Object b;

    public bf3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        sva svaVar;
        d94 d94Var;
        dn0 dn0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lf3 lf3Var = (lf3) obj;
                if (lf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (svaVar = lf3Var.i) != null && svaVar.b && (d94Var = lf3Var.a) != null) {
                    d94Var.h.c(10, null).b();
                    return;
                }
                return;
            case 1:
                ((pf3) obj).i.C();
                return;
            case 2:
                ly0[] ly0VarArr = (ly0[]) obj;
                ly0 ly0Var = ly0VarArr[0];
                if (ly0Var != null) {
                    ly0Var.dismiss();
                    ly0VarArr[0] = null;
                    return;
                }
                return;
            case 3:
                os3 q = os3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new ks3(q, (byte) 0));
                return;
            case 4:
                ((qm3) obj).updateColors();
                return;
            case 5:
                ((mgc) obj).updateColors();
                return;
            case 6:
                ((m9) obj).updateColors();
                return;
            case 7:
                ((rl3) ((fp2) obj).b).g0.setAlpha(1.0f);
                return;
            case 8:
                Bundle bundle = new Bundle();
                rl3 rl3Var = ((cl3) obj).a;
                bundle.putLong("user_id", nic.h(rl3.F0(rl3Var)).e());
                bundle.putBoolean("my_profile", true);
                rl3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                rl3 rl3Var2 = ((fl3) obj).I0;
                rl3Var2.showDialog(new mr8((e) rl3Var2, 9, true));
                rl3Var2.A0.setIsEditing(false);
                rl3Var2.d5(false);
                return;
            case 10:
                rl3 rl3Var3 = ((il3) obj).b;
                rl3Var3.A0.setIsEditing(true);
                rl3Var3.d5(true);
                return;
            case 11:
                sl3 sl3Var = (sl3) obj;
                sl3Var.a.a(!dn0Var.f, true);
                pl.f3(sl3Var.f, 3000L);
                return;
            case 12:
                ((b4a) obj).W(false);
                return;
            case 13:
                z3a z3aVar = (z3a) obj;
                uj4 uj4Var = z3aVar.B0;
                if (uj4Var != null) {
                    ((wi3) uj4Var).i(false, null, z3aVar.z0, z3aVar.A0);
                    return;
                }
                return;
            case 14:
                qn3 qn3Var = (qn3) obj;
                qn3Var.c = nn3.d;
                qn3Var.J.clear();
                int i = qn3Var.G0;
                if (i >= 0 && i < qn3Var.b()) {
                    qn3Var.g(qn3Var.G0);
                }
                qn3Var.P();
                return;
            case 15:
                wn3 wn3Var = ((un3) obj).d;
                wn3Var.s = false;
                wn3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(wn3Var);
                wn3Var.G = 0L;
                uzc uzcVar = (uzc) wn3Var;
                vzc vzcVar = uzcVar.M;
                if (vzcVar.d == uzcVar) {
                    vzcVar.h();
                    return;
                }
                return;
            case 16:
                ((yn3) obj).c(null, null);
                return;
            case 17:
                pl.G3((vy1) obj);
                return;
            case 18:
                ((ys3) obj).a(false);
                return;
            case 19:
                ((lv3) obj).a();
                return;
            case 20:
                pl.v1(((oba) obj).b.getEditText());
                return;
            case 21:
                ((pw3) obj).e();
                return;
            case 22:
                ((xw3) obj).removeSelfFromStack();
                return;
            case 23:
                EglBase10Impl.EglConnection.b((EglBase10Impl.EglConnection) obj);
                return;
            case 24:
                EglBase14Impl.EglConnection.a((EglBase14Impl.EglConnection) obj);
                return;
            case 25:
                EglRenderer.h((EglRenderer) obj);
                return;
            case 26:
                ((EglBase.EglConnection) obj).release();
                return;
            case 27:
                l11.u(((nx3) ((fv) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 28:
                nx3 nx3Var = ((mx3) obj).a;
                nx3Var.n1.setVisibility(4);
                nx3Var.m1.setVisibility(4);
                ImageView imageView = nx3Var.s1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            default:
                yx3 yx3Var = (yx3) obj;
                ArrayList arrayList = yx3Var.y;
                ArrayList arrayList2 = yx3Var.x;
                if (yx3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = yx3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = yx3Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new TLRPC.TL_dataJSON();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList.get(i2)).intValue() + 1);
                            jSONObject2.put("t", ((float) ((Long) arrayList2.get(i2)).longValue()) / 1000.0f);
                            jSONArray.put(i2, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tL_sendMessageEmojiInteraction.interaction.data = jSONObject.toString();
                        TLRPC.TL_messages_setTyping tL_messages_setTyping = new TLRPC.TL_messages_setTyping();
                        long j = yx3Var.K;
                        if (j != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = kh7.s1(yx3Var.b).j1(yx3Var.J);
                        ConnectionsManager.getInstance(yx3Var.b).sendRequest(tL_messages_setTyping, null);
                        yx3Var.r = 0;
                        yx3Var.w = null;
                        yx3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                    } catch (JSONException e) {
                        yx3Var.r = 0;
                        yx3Var.w = null;
                        yx3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                        ef4.g(e, true);
                    }
                }
                yx3Var.E = null;
                return;
        }
    }
}
