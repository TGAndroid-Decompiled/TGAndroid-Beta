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
public final class vu0 implements View.OnClickListener {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final KeyEvent.Callback d;
    public final Object e;
    public final Object f;
    public final Object h;

    public vu0(iv0 iv0Var, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, o oVar, int i, long j, xw0 xw0Var) {
        this.d = iv0Var;
        this.e = tL_messages_preparedInlineMessage;
        this.f = oVar;
        this.c = i;
        this.b = j;
        this.h = xw0Var;
    }

    @Override
    public final void onClick(View view) {
        xw0 xw0Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                final iv0 iv0Var = (iv0) callback;
                final TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage = (TLRPC.TL_messages_preparedInlineMessage) obj3;
                final o oVar = (o) obj2;
                xw0 xw0Var2 = (xw0) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    iv0Var.V1 = true;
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
                                xw0Var = xw0Var2;
                            } else {
                                xw0Var = xw0Var2;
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
                            xw0Var2 = xw0Var;
                            i = i2;
                        }
                    }
                    gv0 gv0Var = new gv0(iv0Var, bundle, oVar);
                    final int i3 = this.c;
                    final long j = this.b;
                    gv0Var.H2 = new aq3() {
                        @Override
                        public final boolean J() {
                            return false;
                        }

                        @Override
                        public final boolean t(gq3 gq3Var, ArrayList arrayList2, CharSequence charSequence, boolean z, boolean z2, int i4, int i5, qkc qkcVar) {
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
                                fi7 fi7Var = null;
                                if (i6 >= size2) {
                                    break;
                                }
                                Object obj4 = arrayList2.get(i6);
                                i6++;
                                dt7 dt7Var = (dt7) obj4;
                                long j2 = dt7Var.a;
                                long j3 = dt7Var.b;
                                if (!km3.B(j2)) {
                                    int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                                    int i8 = i3;
                                    if (i7 != 0 && (g = pq7.v1(i8).m4.g(-j2, j3)) != null && (message = g.topicStartMessage) != null) {
                                        fi7Var = new fi7(i8, message, false, false);
                                        fi7Var.p = true;
                                    }
                                    fi7 fi7Var2 = fi7Var;
                                    HashMap hashMap = new HashMap();
                                    TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage2 = tL_messages_preparedInlineMessage;
                                    hashMap.put("query_id", String.valueOf(tL_messages_preparedInlineMessage2.query_id));
                                    hashMap.put("id", String.valueOf(tL_messages_preparedInlineMessage2.result.id));
                                    hashMap.put("bot", String.valueOf(j));
                                    eqa.R(i4, j2, 0L, 0L, k5.a(i8), null, fi7Var2, fi7Var2, null, hashMap, tL_messages_preparedInlineMessage2.result, null, T, z2);
                                    if (charSequence != null) {
                                        eqa.B(i8).q0(cqa.b(charSequence.toString(), j2, fi7Var2, fi7Var2, null, true, null, null, null, true, 0, 0, null, false));
                                    }
                                    arrayList3.add(Long.valueOf(j2));
                                }
                            }
                            iv0 iv0Var2 = iv0.this;
                            if (!iv0Var2.W1) {
                                iv0Var2.W1 = true;
                                if (arrayList3.size() <= 0) {
                                    str = "USER_DECLINED";
                                }
                                oVar.a(str, arrayList3);
                            }
                            if (qkcVar != null) {
                                qkcVar.finishFragment();
                                gq3Var.removeSelfFromStack();
                                return true;
                            }
                            gq3Var.finishFragment();
                            return true;
                        }

                        @Override
                        public final boolean v(gq3 gq3Var) {
                            return false;
                        }
                    };
                    T.presentFragment(gv0Var);
                    iv0Var.dismiss();
                    xw0Var2.run();
                    return;
                }
                return;
            default:
                nu6 nu6Var = (nu6) callback;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                f81 f81Var = nu6Var.b;
                if (!f81Var.U) {
                    f81Var.setLoading(true);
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
                    JSONObject u = sz0.u(null, false);
                    if (u != null) {
                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                        tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                        tL_dataJSON.data = u.toString();
                    }
                    nu6Var.w.getConnectionsManager().sendRequest(tLMethod_payments_getPaymentForm, new zi5(nu6Var, tL_inputInvoicePremiumAuthCode, tL_inputStorePaymentAuthCode, (byte) 10), 74);
                    return;
                }
                return;
        }
    }

    public vu0(nu6 nu6Var, String str, long j, String str2, String str3, int i) {
        this.d = nu6Var;
        this.e = str;
        this.b = j;
        this.f = str2;
        this.h = str3;
        this.c = i;
    }
}
