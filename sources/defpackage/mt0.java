package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class mt0 implements View.OnClickListener {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final KeyEvent.Callback d;
    public final Object e;
    public final Object f;
    public final Object h;

    public mt0(st0 st0Var, aod aodVar, p pVar, int i, long j, hv0 hv0Var) {
        this.d = st0Var;
        this.e = aodVar;
        this.f = pVar;
        this.c = i;
        this.b = j;
        this.h = hv0Var;
    }

    @Override
    public final void onClick(View view) {
        hv0 hv0Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                final st0 st0Var = (st0) callback;
                final aod aodVar = (aod) obj3;
                final p pVar = (p) obj2;
                hv0 hv0Var2 = (hv0) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    st0Var.V1 = true;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 1);
                    if (!aodVar.peer_types.isEmpty()) {
                        bundle.putBoolean("allowGroups", false);
                        bundle.putBoolean("allowMegagroups", false);
                        bundle.putBoolean("allowLegacyGroups", false);
                        bundle.putBoolean("allowUsers", false);
                        bundle.putBoolean("allowChannels", false);
                        bundle.putBoolean("allowBots", false);
                        ArrayList<jzb> arrayList = aodVar.peer_types;
                        int size = arrayList.size();
                        while (i < size) {
                            jzb jzbVar = arrayList.get(i);
                            int i2 = i + 1;
                            jzb jzbVar2 = jzbVar;
                            if (jzbVar2 == jzb.inlineQueryPeerTypePM) {
                                bundle.putBoolean("allowUsers", true);
                                hv0Var = hv0Var2;
                            } else {
                                hv0Var = hv0Var2;
                                if (jzbVar2 == jzb.inlineQueryPeerTypeBotPM) {
                                    bundle.putBoolean("allowBots", true);
                                } else if (jzbVar2 == jzb.inlineQueryPeerTypeBroadcast) {
                                    bundle.putBoolean("allowChannels", true);
                                } else if (jzbVar2 == jzb.inlineQueryPeerTypeChat) {
                                    bundle.putBoolean("allowLegacyGroups", true);
                                } else if (jzbVar2 == jzb.inlineQueryPeerTypeMegagroup) {
                                    bundle.putBoolean("allowMegagroups", true);
                                }
                            }
                            hv0Var2 = hv0Var;
                            i = i2;
                        }
                    }
                    qt0 qt0Var = new qt0(st0Var, bundle, pVar);
                    final int i3 = this.c;
                    final long j = this.b;
                    qt0Var.H2 = new dl3() {
                        @Override
                        public final boolean J() {
                            return false;
                        }

                        @Override
                        public final boolean t(jl3 jl3Var, ArrayList arrayList2, CharSequence charSequence, boolean z, boolean z2, int i4, int i5, l6f l6fVar) {
                            String str;
                            fyb g;
                            fac facVar;
                            ArrayList arrayList3 = new ArrayList();
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (true) {
                                str = null;
                                r5 = null;
                                r5 = null;
                                z77 z77Var = null;
                                if (i6 >= size2) {
                                    break;
                                }
                                Object obj4 = arrayList2.get(i6);
                                i6++;
                                vi7 vi7Var = (vi7) obj4;
                                long j2 = vi7Var.a;
                                long j3 = vi7Var.b;
                                if (!nth.B(j2)) {
                                    int i7 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                                    int i8 = i3;
                                    if (i7 != 0 && (g = gg7.w1(i8).m4.g(-j2, j3)) != null && (facVar = g.topicStartMessage) != null) {
                                        z77Var = new z77(i8, facVar, false, false);
                                        z77Var.p = true;
                                    }
                                    z77 z77Var2 = z77Var;
                                    HashMap hashMap = new HashMap();
                                    aod aodVar2 = aodVar;
                                    hashMap.put("query_id", String.valueOf(aodVar2.query_id));
                                    hashMap.put("id", String.valueOf(aodVar2.result.id));
                                    hashMap.put("bot", String.valueOf(j));
                                    hba.R(i4, j2, 0L, 0L, l5.a(i8), null, z77Var2, z77Var2, null, aodVar2.result, null, hashMap, T, z2);
                                    if (charSequence != null) {
                                        hba.B(i8).q0(fba.d(charSequence.toString(), j2, z77Var2, z77Var2, null, true, null, null, null, true, 0, 0, null, false));
                                    }
                                    arrayList3.add(Long.valueOf(j2));
                                }
                            }
                            st0 st0Var2 = st0.this;
                            if (!st0Var2.W1) {
                                st0Var2.W1 = true;
                                if (arrayList3.size() <= 0) {
                                    str = "USER_DECLINED";
                                }
                                pVar.a(str, arrayList3);
                            }
                            if (l6fVar != null) {
                                l6fVar.finishFragment();
                                jl3Var.removeSelfFromStack();
                                return true;
                            }
                            jl3Var.finishFragment();
                            return true;
                        }

                        @Override
                        public final boolean w(jl3 jl3Var) {
                            return false;
                        }
                    };
                    T.presentFragment(qt0Var);
                    st0Var.dismiss();
                    hv0Var2.run();
                    return;
                }
                return;
            default:
                dl6 dl6Var = (dl6) callback;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                k61 k61Var = dl6Var.b;
                if (!k61Var.U) {
                    k61Var.setLoading(true);
                    ?? tLObject = new TLObject();
                    tLObject.currency = str;
                    tLObject.amount = this.b;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "";
                    }
                    tLObject.phone_code_hash = str2;
                    tLObject.phone_number = str3;
                    tLObject.premium_days = this.c;
                    ?? tLObject2 = new TLObject();
                    tLObject2.purpose = tLObject;
                    ?? tLMethod = new TLMethod();
                    tLMethod.invoice = tLObject2;
                    JSONObject u = cy0.u(null, false);
                    if (u != null) {
                        ?? tLObject3 = new TLObject();
                        tLMethod.theme_params = tLObject3;
                        tLObject3.data = u.toString();
                    }
                    dl6Var.w.getConnectionsManager().sendRequest(tLMethod, new ub5(dl6Var, tLObject2, tLObject, (byte) 10), 74);
                    return;
                }
                return;
        }
    }

    public mt0(dl6 dl6Var, String str, long j, String str2, String str3, int i) {
        this.d = dl6Var;
        this.e = str;
        this.b = j;
        this.f = str2;
        this.h = str3;
        this.c = i;
    }
}
