package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vt0 implements View.OnClickListener {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final KeyEvent.Callback d;
    public final Object e;
    public final Object f;
    public final Object h;

    public vt0(iu0 iu0Var, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, o oVar, int i, long j, yv0 yv0Var) {
        this.d = iu0Var;
        this.e = tL_messages_preparedInlineMessage;
        this.f = oVar;
        this.c = i;
        this.b = j;
        this.h = yv0Var;
    }

    @Override
    public final void onClick(View view) {
        yv0 yv0Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                final iu0 iu0Var = (iu0) callback;
                final TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage = (TLRPC.TL_messages_preparedInlineMessage) obj3;
                final o oVar = (o) obj2;
                yv0 yv0Var2 = (yv0) obj;
                final e S = LaunchActivity.S();
                if (S != null) {
                    iu0Var.V1 = true;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 1);
                    if (!tL_messages_preparedInlineMessage.peer_types.isEmpty()) {
                        bundle.putBoolean("allowGroups", false);
                        bundle.putBoolean("allowMegagroups", false);
                        bundle.putBoolean("allowLegacyGroups", false);
                        bundle.putBoolean("allowUsers", false);
                        bundle.putBoolean("allowChannels", false);
                        bundle.putBoolean("allowBots", false);
                        ArrayList<TLRPC.InlineQueryPeerType> arrayList = tL_messages_preparedInlineMessage.peer_types;
                        int size = arrayList.size();
                        while (i < size) {
                            TLRPC.InlineQueryPeerType inlineQueryPeerType = arrayList.get(i);
                            int i2 = i + 1;
                            TLRPC.InlineQueryPeerType inlineQueryPeerType2 = inlineQueryPeerType;
                            if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypePM) {
                                bundle.putBoolean("allowUsers", true);
                                yv0Var = yv0Var2;
                            } else {
                                yv0Var = yv0Var2;
                                if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeBotPM) {
                                    bundle.putBoolean("allowBots", true);
                                } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeBroadcast) {
                                    bundle.putBoolean("allowChannels", true);
                                } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeChat) {
                                    bundle.putBoolean("allowLegacyGroups", true);
                                } else if (inlineQueryPeerType2 instanceof TLRPC.TL_inlineQueryPeerTypeMegagroup) {
                                    bundle.putBoolean("allowMegagroups", true);
                                }
                            }
                            yv0Var2 = yv0Var;
                            i = i2;
                        }
                    }
                    gu0 gu0Var = new gu0(iu0Var, bundle, oVar);
                    final int i3 = this.c;
                    final long j = this.b;
                    gu0Var.H2 = new vo3() {
                        @Override
                        public final boolean I() {
                            return false;
                        }

                        @Override
                        public final boolean t(bp3 bp3Var, ArrayList arrayList2, CharSequence charSequence, boolean z, boolean z2, int i4, int i5, lic licVar) {
                            String str;
                            TLRPC.TL_forumTopic f;
                            TLRPC.Message message;
                            ArrayList arrayList3 = new ArrayList();
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (true) {
                                str = null;
                                r5 = null;
                                r5 = null;
                                ug7 ug7Var = null;
                                if (i6 >= size2) {
                                    break;
                                }
                                Object obj4 = arrayList2.get(i6);
                                i6++;
                                rr7 rr7Var = (rr7) obj4;
                                long j2 = rr7Var.a;
                                long j3 = rr7Var.b;
                                if (!gl3.B(j2)) {
                                    int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                                    int i8 = i3;
                                    if (i7 != 0 && (f = ep7.s1(i8).m4.f(-j2, j3)) != null && (message = f.topicStartMessage) != null) {
                                        ug7Var = new ug7(i8, message, false, false);
                                        ug7Var.p = true;
                                    }
                                    ug7 ug7Var2 = ug7Var;
                                    HashMap hashMap = new HashMap();
                                    TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage2 = tL_messages_preparedInlineMessage;
                                    hashMap.put("query_id", String.valueOf(tL_messages_preparedInlineMessage2.query_id));
                                    hashMap.put("id", String.valueOf(tL_messages_preparedInlineMessage2.result.id));
                                    hashMap.put("bot", String.valueOf(j));
                                    noa.R(i4, j2, 0L, 0L, k5.a(i8), null, ug7Var2, ug7Var2, null, hashMap, tL_messages_preparedInlineMessage2.result, null, S, z2);
                                    if (charSequence != null) {
                                        noa.B(i8).q0(loa.b(charSequence.toString(), j2, ug7Var2, ug7Var2, null, true, null, null, null, true, 0, 0, null, false));
                                    }
                                    arrayList3.add(Long.valueOf(j2));
                                }
                            }
                            iu0 iu0Var2 = iu0.this;
                            if (!iu0Var2.W1) {
                                iu0Var2.W1 = true;
                                if (arrayList3.size() <= 0) {
                                    str = "USER_DECLINED";
                                }
                                oVar.a(str, arrayList3);
                            }
                            if (licVar != null) {
                                licVar.finishFragment();
                                bp3Var.removeSelfFromStack();
                                return true;
                            }
                            bp3Var.finishFragment();
                            return true;
                        }

                        @Override
                        public final boolean v(bp3 bp3Var) {
                            return false;
                        }
                    };
                    S.presentFragment(gu0Var);
                    iu0Var.dismiss();
                    yv0Var2.run();
                    return;
                }
                return;
            default:
                dt6 dt6Var = (dt6) callback;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                f71 f71Var = dt6Var.b;
                if (!f71Var.U) {
                    f71Var.setLoading(true);
                    TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = new TLRPC.TL_inputStorePaymentAuthCode();
                    tL_inputStorePaymentAuthCode.currency = str;
                    tL_inputStorePaymentAuthCode.amount = this.b;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "";
                    }
                    tL_inputStorePaymentAuthCode.phone_code_hash = str2;
                    tL_inputStorePaymentAuthCode.phone_number = str3;
                    tL_inputStorePaymentAuthCode.premium_days = this.c;
                    TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = new TLRPC.TL_inputInvoicePremiumAuthCode();
                    tL_inputInvoicePremiumAuthCode.purpose = tL_inputStorePaymentAuthCode;
                    TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
                    tL_payments_getPaymentForm.invoice = tL_inputInvoicePremiumAuthCode;
                    JSONObject u = ty0.u(null, false);
                    if (u != null) {
                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                        tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                        tL_dataJSON.data = u.toString();
                        tL_payments_getPaymentForm.flags |= 1;
                    }
                    dt6Var.w.getConnectionsManager().sendRequest(tL_payments_getPaymentForm, new sh5(dt6Var, tL_inputInvoicePremiumAuthCode, tL_inputStorePaymentAuthCode, (byte) 10), 74);
                    return;
                }
                return;
        }
    }

    public vt0(dt6 dt6Var, String str, long j, String str2, String str3, int i) {
        this.d = dt6Var;
        this.e = str;
        this.b = j;
        this.f = str2;
        this.h = str3;
        this.c = i;
    }
}
