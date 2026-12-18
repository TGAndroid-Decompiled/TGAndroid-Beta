package defpackage;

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
public final class pi3 implements Runnable {
    public final byte a;
    public final Object b;

    public pi3(wi3 wi3Var, vi3 vi3Var) {
        this.a = (byte) 0;
        this.b = wi3Var;
    }

    @Override
    public final void run() {
        int i;
        fo0 fo0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wi3) obj).h.Z();
                return;
            case 1:
                ((syc) obj).g0();
                return;
            case 2:
                ((zi3) obj).i.l0();
                return;
            case 3:
                jz0[] jz0VarArr = (jz0[]) obj;
                jz0 jz0Var = jz0VarArr[0];
                if (jz0Var != null) {
                    jz0Var.dismiss();
                    jz0VarArr[0] = null;
                    return;
                }
                return;
            case 4:
                bw3 q = bw3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new xv3(q, (byte) 0));
                return;
            case 5:
                ((aq3) obj).updateColors();
                return;
            case 6:
                ((vrc) obj).updateColors();
                return;
            case 7:
                ((o9) obj).updateColors();
                return;
            case 8:
                ((bp3) ((xj2) obj).b).j0.setAlpha(1.0f);
                return;
            case 9:
                Bundle bundle = new Bundle();
                bp3 bp3Var = ((mo3) obj).a;
                i = ((e) bp3Var).currentAccount;
                bundle.putLong("user_id", ztc.h(i).e());
                bundle.putBoolean("my_profile", true);
                bp3Var.presentFragment(new ProfileActivity(bundle, null));
                return;
            case 10:
                bp3 bp3Var2 = ((po3) obj).L0;
                bp3Var2.showDialog(new m09((e) bp3Var2, 9, true));
                bp3Var2.D0.setIsEditing(false);
                bp3Var2.l5(false);
                return;
            case 11:
                bp3 bp3Var3 = ((so3) obj).b;
                bp3Var3.D0.setIsEditing(true);
                bp3Var3.l5(true);
                return;
            case 12:
                cp3 cp3Var = (cp3) obj;
                cp3Var.a.a(!fo0Var.f, true);
                cm.g3(cp3Var.f, 3000L);
                return;
            case 13:
                ((yda) obj).W(false);
                return;
            case 14:
                gr3 gr3Var = ((er3) obj).d;
                gr3Var.s = false;
                gr3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(gr3Var);
                gr3Var.J = 0L;
                zcd zcdVar = (zcd) gr3Var;
                add addVar = zcdVar.P;
                if (addVar.d == zcdVar) {
                    addVar.h();
                    return;
                }
                return;
            case 15:
                ((ir3) obj).d(null, null);
                return;
            case 16:
                cm.H3((yz1) obj);
                return;
            case 17:
                ((lw3) obj).a(false);
                return;
            case 18:
                ((vy3) obj).a();
                return;
            case 19:
                cm.w1(((rla) obj).b.getEditText());
                return;
            case 20:
                ((yz3) obj).e();
                return;
            case 21:
                ((h04) obj).removeSelfFromStack();
                return;
            case 22:
                ((EglBase10Impl.EglConnection) obj).lambda$new$0();
                return;
            case 23:
                EglBase14Impl.EglConnection.a((EglBase14Impl.EglConnection) obj);
                return;
            case 24:
                EglRenderer.h((EglRenderer) obj);
                return;
            case 25:
                ((EglBase.EglConnection) obj).release();
                return;
            case 26:
                l21.u(((f14) ((rv) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 27:
                f14 f14Var = ((e14) obj).a;
                f14Var.q1.setVisibility(4);
                f14Var.p1.setVisibility(4);
                ImageView imageView = f14Var.v1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 28:
                q14 q14Var = (q14) obj;
                ArrayList arrayList = q14Var.y;
                ArrayList arrayList2 = q14Var.x;
                if (q14Var.r != 0) {
                    TLRPC.TL_sendMessageEmojiInteraction tL_sendMessageEmojiInteraction = new TLRPC.TL_sendMessageEmojiInteraction();
                    tL_sendMessageEmojiInteraction.msg_id = q14Var.r;
                    tL_sendMessageEmojiInteraction.emoticon = q14Var.w;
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
                        long j = q14Var.N;
                        if (j != 0) {
                            tL_messages_setTyping.top_msg_id = (int) j;
                            tL_messages_setTyping.flags |= 1;
                        }
                        tL_messages_setTyping.action = tL_sendMessageEmojiInteraction;
                        tL_messages_setTyping.peer = ep7.s1(q14Var.b).j1(q14Var.M);
                        ConnectionsManager.getInstance(q14Var.b).sendRequest(tL_messages_setTyping, null);
                        q14Var.r = 0;
                        q14Var.w = null;
                        q14Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                    } catch (JSONException e) {
                        q14Var.r = 0;
                        q14Var.w = null;
                        q14Var.s = 0L;
                        arrayList2.clear();
                        arrayList.clear();
                        pj4.g(e, true);
                    }
                }
                q14Var.H = null;
                return;
            default:
                w41.e();
                m09 m09Var = new m09((e) new nw0((xb8) obj), 14, false);
                m09Var.setOnDismissListener(new h5((byte) 6));
                m09Var.show();
                return;
        }
    }

    public pi3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
