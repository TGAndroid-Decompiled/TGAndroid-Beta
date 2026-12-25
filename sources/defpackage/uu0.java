package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class uu0 implements View.OnClickListener {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final KeyEvent.Callback d;
    public final Object e;
    public final Object f;
    public final Object h;

    public uu0(hv0 hv0Var, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, o oVar, int i, long j, ww0 ww0Var) {
        this.d = hv0Var;
        this.e = tL_messages_preparedInlineMessage;
        this.f = oVar;
        this.c = i;
        this.b = j;
        this.h = ww0Var;
    }

    @Override
    public final void onClick(View view) {
        ww0 ww0Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                final hv0 hv0Var = (hv0) callback;
                final TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage = (TLRPC.TL_messages_preparedInlineMessage) obj3;
                final o oVar = (o) obj2;
                ww0 ww0Var2 = (ww0) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    hv0Var.V1 = true;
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
                                ww0Var = ww0Var2;
                            } else {
                                ww0Var = ww0Var2;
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
                            ww0Var2 = ww0Var;
                            i = i2;
                        }
                    }
                    fv0 fv0Var = new fv0(hv0Var, bundle, oVar);
                    final int i3 = this.c;
                    final long j = this.b;
                    fv0Var.H2 = new yp3() {
                        @Override
                        public final boolean J() {
                            return false;
                        }

                        @Override
                        public final boolean t(eq3 eq3Var, ArrayList arrayList2, CharSequence charSequence, boolean z, boolean z2, int i4, int i5, gjc gjcVar) {
                            String str;
                            TLRPC.TL_forumTopic g;
                            TLRPC.Message message;
                            ArrayList arrayList3 = new ArrayList();
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (true) {
                                str = null;
                                r5 = null;
                                r5 = null;
                                qh7 qh7Var = null;
                                if (i6 >= size2) {
                                    break;
                                }
                                Object obj4 = arrayList2.get(i6);
                                i6++;
                                ps7 ps7Var = (ps7) obj4;
                                long j2 = ps7Var.a;
                                long j3 = ps7Var.b;
                                if (!im3.B(j2)) {
                                    int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                                    int i8 = i3;
                                    if (i7 != 0 && (g = cq7.w1(i8).m4.g(-j2, j3)) != null && (message = g.topicStartMessage) != null) {
                                        qh7Var = new qh7(i8, message, false, false);
                                        qh7Var.p = true;
                                    }
                                    qh7 qh7Var2 = qh7Var;
                                    HashMap hashMap = new HashMap();
                                    TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage2 = tL_messages_preparedInlineMessage;
                                    hashMap.put("query_id", String.valueOf(tL_messages_preparedInlineMessage2.query_id));
                                    hashMap.put("id", String.valueOf(tL_messages_preparedInlineMessage2.result.id));
                                    hashMap.put("bot", String.valueOf(j));
                                    epa.R(i4, j2, 0L, 0L, k5.a(i8), null, qh7Var2, qh7Var2, null, hashMap, tL_messages_preparedInlineMessage2.result, null, T, z2);
                                    if (charSequence != null) {
                                        epa.B(i8).q0(cpa.b(charSequence.toString(), j2, qh7Var2, qh7Var2, null, true, null, null, null, true, 0, 0, null, false));
                                    }
                                    arrayList3.add(Long.valueOf(j2));
                                }
                            }
                            hv0 hv0Var2 = hv0.this;
                            if (!hv0Var2.W1) {
                                hv0Var2.W1 = true;
                                if (arrayList3.size() <= 0) {
                                    str = "USER_DECLINED";
                                }
                                oVar.a(str, arrayList3);
                            }
                            if (gjcVar != null) {
                                gjcVar.finishFragment();
                                eq3Var.removeSelfFromStack();
                                return true;
                            }
                            eq3Var.finishFragment();
                            return true;
                        }

                        @Override
                        public final boolean v(eq3 eq3Var) {
                            return false;
                        }
                    };
                    T.presentFragment(fv0Var);
                    hv0Var.dismiss();
                    ww0Var2.run();
                    return;
                }
                return;
            default:
                ku6 ku6Var = (ku6) callback;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                d81 d81Var = ku6Var.b;
                if (!d81Var.U) {
                    d81Var.setLoading(true);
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
                    TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
                    tLMethod_payments_getPaymentForm.invoice = tL_inputInvoicePremiumAuthCode;
                    JSONObject u = rz0.u(null, false);
                    if (u != null) {
                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                        tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                        tL_dataJSON.data = u.toString();
                    }
                    ku6Var.w.getConnectionsManager().sendRequest(tLMethod_payments_getPaymentForm, new vi5(ku6Var, tL_inputInvoicePremiumAuthCode, tL_inputStorePaymentAuthCode, (byte) 10), 74);
                    return;
                }
                return;
        }
    }

    public uu0(ku6 ku6Var, String str, long j, String str2, String str3, int i) {
        this.d = ku6Var;
        this.e = str;
        this.b = j;
        this.f = str2;
        this.h = str3;
        this.c = i;
    }
}
