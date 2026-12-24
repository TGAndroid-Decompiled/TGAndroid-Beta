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
public final class dt0 implements View.OnClickListener {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final KeyEvent.Callback d;
    public final Object e;
    public final Object f;
    public final Object h;

    public dt0(qt0 qt0Var, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, p pVar, int i, long j, gv0 gv0Var) {
        this.d = qt0Var;
        this.e = tL_messages_preparedInlineMessage;
        this.f = pVar;
        this.c = i;
        this.b = j;
        this.h = gv0Var;
    }

    @Override
    public final void onClick(View view) {
        gv0 gv0Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                final qt0 qt0Var = (qt0) callback;
                final TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage = (TLRPC.TL_messages_preparedInlineMessage) obj3;
                final p pVar = (p) obj2;
                gv0 gv0Var2 = (gv0) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    qt0Var.S1 = true;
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
                                gv0Var = gv0Var2;
                            } else {
                                gv0Var = gv0Var2;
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
                            gv0Var2 = gv0Var;
                            i = i2;
                        }
                    }
                    ot0 ot0Var = new ot0(qt0Var, bundle, pVar);
                    final int i3 = this.c;
                    final long j = this.b;
                    ot0Var.E2 = new im3() {
                        @Override
                        public final boolean H() {
                            return false;
                        }

                        @Override
                        public final boolean r(om3 om3Var, ArrayList arrayList2, CharSequence charSequence, boolean z, boolean z2, int i4, int i5, scc sccVar) {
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
                                fc7 fc7Var = null;
                                if (i6 >= size2) {
                                    break;
                                }
                                Object obj4 = arrayList2.get(i6);
                                i6++;
                                dn7 dn7Var = (dn7) obj4;
                                long j2 = dn7Var.a;
                                long j3 = dn7Var.b;
                                if (!qi3.B(j2)) {
                                    int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                                    int i8 = i3;
                                    if (i7 != 0 && (g = pk7.u1(i8).j4.g(-j2, j3)) != null && (message = g.topicStartMessage) != null) {
                                        fc7Var = new fc7(i8, message, false, false);
                                        fc7Var.p = true;
                                    }
                                    fc7 fc7Var2 = fc7Var;
                                    HashMap hashMap = new HashMap();
                                    TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage2 = tL_messages_preparedInlineMessage;
                                    hashMap.put("query_id", String.valueOf(tL_messages_preparedInlineMessage2.query_id));
                                    hashMap.put("id", String.valueOf(tL_messages_preparedInlineMessage2.result.id));
                                    hashMap.put("bot", String.valueOf(j));
                                    pia.R(i4, j2, 0L, 0L, k5.a(i8), null, fc7Var2, fc7Var2, null, hashMap, tL_messages_preparedInlineMessage2.result, null, T, z2);
                                    if (charSequence != null) {
                                        pia.B(i8).q0(nia.b(charSequence.toString(), j2, fc7Var2, fc7Var2, null, true, null, null, null, true, 0, 0, null, false));
                                    }
                                    arrayList3.add(Long.valueOf(j2));
                                }
                            }
                            qt0 qt0Var2 = qt0.this;
                            if (!qt0Var2.T1) {
                                qt0Var2.T1 = true;
                                if (arrayList3.size() <= 0) {
                                    str = "USER_DECLINED";
                                }
                                pVar.a(str, arrayList3);
                            }
                            if (sccVar != null) {
                                sccVar.finishFragment();
                                om3Var.removeSelfFromStack();
                                return true;
                            }
                            om3Var.finishFragment();
                            return true;
                        }

                        @Override
                        public final boolean t(om3 om3Var) {
                            return false;
                        }
                    };
                    T.presentFragment(ot0Var);
                    qt0Var.dismiss();
                    gv0Var2.run();
                    return;
                }
                return;
            default:
                ko6 ko6Var = (ko6) callback;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                l61 l61Var = ko6Var.b;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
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
                    JSONObject u = by0.u(null, false);
                    if (u != null) {
                        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                        tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                        tL_dataJSON.data = u.toString();
                    }
                    ko6Var.w.getConnectionsManager().sendRequest(tLMethod_payments_getPaymentForm, new jd5(ko6Var, tL_inputInvoicePremiumAuthCode, tL_inputStorePaymentAuthCode, (byte) 10), 74);
                    return;
                }
                return;
        }
    }

    public dt0(ko6 ko6Var, String str, long j, String str2, String str3, int i) {
        this.d = ko6Var;
        this.e = str;
        this.b = j;
        this.f = str2;
        this.h = str3;
        this.c = i;
    }
}
