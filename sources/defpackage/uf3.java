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
import org.telegram.tlgen.TLMethod_messages_setTyping;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.EglBase;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;
public final class uf3 implements Runnable {
    public final byte a;
    public final Object b;

    public uf3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        d0b d0bVar;
        y94 y94Var;
        mn0 mn0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                eg3 eg3Var = (eg3) obj;
                if (eg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (d0bVar = eg3Var.i) != null && d0bVar.b && (y94Var = eg3Var.a) != null) {
                    y94Var.h.c(10, null).b();
                    return;
                }
                return;
            case 1:
                ((ig3) obj).i.v();
                return;
            case 2:
                ry0[] ry0VarArr = (ry0[]) obj;
                ry0 ry0Var = ry0VarArr[0];
                if (ry0Var != null) {
                    ry0Var.dismiss();
                    ry0VarArr[0] = null;
                    return;
                }
                return;
            case 3:
                ot3 q = ot3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new kt3(q, (byte) 0));
                return;
            case 4:
                ((mn3) obj).updateColors();
                return;
            case 5:
                ((ulc) obj).updateColors();
                return;
            case 6:
                ((o9) obj).updateColors();
                return;
            case 7:
                ((om3) ((ui2) obj).b).g0.setAlpha(1.0f);
                return;
            case 8:
                Bundle bundle = new Bundle();
                om3 om3Var = ((yl3) obj).a;
                bundle.putLong("user_id", znc.h(((e) om3Var).currentAccount).e());
                bundle.putBoolean("my_profile", true);
                om3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 9:
                om3 om3Var2 = ((bm3) obj).I0;
                om3Var2.showDialog(new lv8((e) om3Var2, 9, true));
                om3Var2.A0.setIsEditing(false);
                om3Var2.e5(false);
                return;
            case 10:
                om3 om3Var3 = ((em3) obj).b;
                om3Var3.A0.setIsEditing(true);
                om3Var3.e5(true);
                return;
            case 11:
                pm3 pm3Var = (pm3) obj;
                pm3Var.a.a(!mn0Var.f, true);
                bm.h3(pm3Var.f, 3000L);
                return;
            case 12:
                ((d8a) obj).W(false);
                return;
            case 13:
                so3 so3Var = ((qo3) obj).d;
                so3Var.s = false;
                so3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(so3Var);
                so3Var.G = 0L;
                x5d x5dVar = (x5d) so3Var;
                y5d y5dVar = x5dVar.M;
                if (y5dVar.d == x5dVar) {
                    y5dVar.h();
                    return;
                }
                return;
            case 14:
                ((uo3) obj).d(null, null);
                return;
            case 15:
                bm.I3((ty1) obj);
                return;
            case 16:
                ((yt3) obj).a(false);
                return;
            case 17:
                ((jw3) obj).a();
                return;
            case 18:
                bm.x1(((sfa) obj).b.getEditText());
                return;
            case 19:
                ((nx3) obj).e();
                return;
            case 20:
                ((vx3) obj).removeSelfFromStack();
                return;
            case 21:
                ((EglBase10Impl.EglConnection) obj).lambda$new$0();
                return;
            case 22:
                EglBase14Impl.EglConnection.a((EglBase14Impl.EglConnection) obj);
                return;
            case 23:
                EglRenderer.h((EglRenderer) obj);
                return;
            case 24:
                ((EglBase.EglConnection) obj).release();
                return;
            case 25:
                s11.u(((ly3) ((pv) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 26:
                ly3 ly3Var = ((ky3) obj).a;
                ly3Var.n1.setVisibility(4);
                ly3Var.m1.setVisibility(4);
                ImageView imageView = ly3Var.s1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 27:
                wy3 wy3Var = (wy3) obj;
                ArrayList arrayList = wy3Var.y;
                ArrayList arrayList2 = wy3Var.x;
                if (wy3Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = wy3Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = wy3Var.w;
                    tL_sendMessageEmojiInteraction.interaction = new TLRPC.TL_dataJSON();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i = 0; i < arrayList2.size(); i++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList.get(i)).intValue() + 1);
                            jSONObject2.put("t", ((float) ((Long) arrayList2.get(i)).longValue()) / 1000.0f);
                            jSONArray.put(i, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        tL_sendMessageEmojiInteraction.interaction.data = jSONObject.toString();
                        TLMethod_messages_setTyping tLMethod_messages_setTyping = new TLMethod_messages_setTyping();
                        long j = wy3Var.K;
                        if (j != 0) {
                            tLMethod_messages_setTyping.top_msg_id = (int) j;
                            tLMethod_messages_setTyping.flags |= 1;
                        }
                        tLMethod_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tLMethod_messages_setTyping.peer = pk7.u1(wy3Var.b).l1(wy3Var.J);
                        ConnectionsManager.getInstance(wy3Var.b).sendRequest(tLMethod_messages_setTyping, null);
                        wy3Var.r = 0;
                        wy3Var.w = null;
                        wy3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                    } catch (JSONException e) {
                        wy3Var.r = 0;
                        wy3Var.w = null;
                        wy3Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                        zf4.g(e, true);
                    }
                }
                wy3Var.E = null;
                return;
            case 28:
                b41.e();
                lv8 lv8Var = new lv8((e) new vv0((a78) obj), 14, false);
                lv8Var.setOnDismissListener(new h5((byte) 6));
                lv8Var.show();
                return;
            default:
                ((hz3) obj).F();
                return;
        }
    }
}
