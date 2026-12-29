package defpackage;

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vi implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public vi(int i, xh0 xh0Var, e eVar, m7e m7eVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = xh0Var;
        this.e = eVar;
        this.d = m7eVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        long j;
        boolean z;
        long j2;
        long j3;
        String str3;
        String str4;
        boolean z2;
        byte b = this.a;
        int i = this.b;
        boolean z3 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                ze zeVar = (ze) obj2;
                e eVar = (e) obj;
                if (tL_error == null) {
                    nm.h3(new xe7(sharedPreferences, (hcd) tLObject, zeVar, this.b, eVar, (byte) 3));
                    return;
                } else {
                    nm.h3(new ce(zeVar, (byte) 3));
                    return;
                }
            case 1:
                nm.h3(new pg((mp5) obj3, (my) obj2, tL_error, tLObject, this.b, (nv) obj, (byte) 1));
                return;
            case 2:
                nm.h3(new pg((hx0) obj3, tLObject, this.b, (dx0) obj2, (fx0) obj, tL_error, (byte) 3));
                return;
            case 3:
                nm.h3(new xe7((yh3) obj3, tLObject, (g8c) obj2, this.b, (int[]) obj, (byte) 11));
                return;
            case 4:
                String str5 = LaunchActivity.I1;
                nm.i3(new xe7((LaunchActivity) obj3, tLObject, (Uri) obj, this.b, (ze) obj2, (byte) 17), 2L);
                return;
            case 5:
                zz6 zz6Var = (zz6) obj3;
                String str6 = (String) obj2;
                String str7 = (String) obj;
                if (tLObject != null) {
                    y1c y1cVar = (y1c) tLObject;
                    if (i != -1 && !y1cVar.lang_code.equals(str6)) {
                        zz6Var.getMessagesStorage().a.b(new px6(zz6Var, str7, (byte) 1));
                        return;
                    }
                    zz6Var.getMessagesStorage().a.b(new un6(zz6Var, y1cVar, str7, (byte) 14));
                    nm.h3(new mz6(zz6Var, (byte) 10));
                    return;
                }
                nm.h3(new px6(zz6Var, str7, (byte) 2));
                return;
            case 6:
                mk7 mk7Var = (mk7) obj3;
                String str8 = (String) obj2;
                String str9 = (String) obj;
                int i2 = mk7Var.u2;
                int i3 = this.b;
                if (i3 == i2) {
                    String str10 = "proxyDialogAddress";
                    if (tLObject instanceof fcd) {
                        mk7Var.r2 = ((fcd) tLObject).expires;
                        nm.h3(new ze7(mk7Var, (byte) 15));
                        z = true;
                        str = "proxyDialogAddress";
                        str2 = "proxy_dialog";
                        j = 0;
                    } else if (!(tLObject instanceof ecd)) {
                        str = "proxyDialogAddress";
                        str2 = "proxy_dialog";
                        j = 0;
                        mk7Var.r2 = mk7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z = true;
                    } else {
                        ecd ecdVar = (ecd) tLObject;
                        ukc ukcVar = ecdVar.peer;
                        if (ukcVar == null) {
                            str3 = "proxyDialogAddress";
                            str4 = str9;
                            j3 = 0;
                            j2 = 0;
                        } else {
                            j2 = 0;
                            j3 = ukcVar.user_id;
                            if (j3 != 0) {
                                str3 = "proxyDialogAddress";
                            } else {
                                long j4 = ukcVar.chat_id;
                                if (j4 == 0) {
                                    str3 = "proxyDialogAddress";
                                    j3 = -ukcVar.channel_id;
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 < ecdVar.chats.size()) {
                                            bxb bxbVar = ecdVar.chats.get(i4);
                                            str4 = str9;
                                            if (bxbVar.id == ecdVar.peer.channel_id) {
                                                if (bxbVar.kicked || bxbVar.restricted) {
                                                    z3 = true;
                                                }
                                            } else {
                                                i4++;
                                                str9 = str4;
                                            }
                                        } else {
                                            str4 = str9;
                                        }
                                    }
                                    z3 = false;
                                } else {
                                    j3 = -j4;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < ecdVar.chats.size()) {
                                            bxb bxbVar2 = ecdVar.chats.get(i5);
                                            str3 = str10;
                                            if (bxbVar2.id == ecdVar.peer.chat_id) {
                                                if (bxbVar2.kicked || bxbVar2.restricted) {
                                                    z2 = true;
                                                }
                                            } else {
                                                i5++;
                                                str10 = str3;
                                            }
                                        } else {
                                            str3 = str10;
                                        }
                                    }
                                    z2 = false;
                                    z3 = z2;
                                }
                            }
                            str4 = str9;
                        }
                        mk7Var.x2 = j3;
                        if (ecdVar.proxy) {
                            mk7Var.y2 = 0;
                        } else if (!TextUtils.isEmpty(ecdVar.psa_type)) {
                            mk7Var.y2 = 1;
                            mk7Var.A2 = ecdVar.psa_type;
                        } else {
                            mk7Var.y2 = 2;
                        }
                        mk7Var.B2 = sh4.q(str8, str4);
                        mk7Var.z2 = ecdVar.psa_message;
                        mk7Var.r2 = ecdVar.expires;
                        SharedPreferences.Editor edit = mk7.g1().edit();
                        edit.putLong("proxy_dialog", mk7Var.x2);
                        str = str3;
                        edit.putString(str, mk7Var.B2);
                        edit.putInt("promo_dialog_type", mk7Var.y2);
                        String str11 = mk7Var.z2;
                        if (str11 != null) {
                            edit.putString("promo_psa_message", str11);
                        } else {
                            edit.remove("promo_psa_message");
                        }
                        String str12 = mk7Var.A2;
                        if (str12 != null) {
                            edit.putString("promo_psa_type", str12);
                        } else {
                            edit.remove("promo_psa_type");
                        }
                        edit.putInt("nextPromoInfoCheckTime", mk7Var.r2);
                        edit.commit();
                        nm.h3(new y57(mk7Var, ecdVar, (byte) 15));
                        str2 = "proxy_dialog";
                        if (!z3) {
                            j = j2;
                            nm.h3(new ef7(mk7Var, j3, ecdVar, i3, (byte) 9));
                        } else {
                            j = j2;
                        }
                        z = z3;
                    }
                    if (z) {
                        mk7Var.x2 = j;
                        mk7.g1().edit().putLong(str2, mk7Var.x2).remove(str).putInt("nextPromoInfoCheckTime", mk7Var.r2).commit();
                        mk7Var.t2 = 0;
                        mk7Var.s2 = false;
                        nm.h3(new ei7(mk7Var, (byte) 19));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                xh0 xh0Var = (xh0) obj3;
                e eVar2 = (e) obj;
                m7e m7eVar = (m7e) obj2;
                if (tLObject instanceof y1d) {
                    mk7.w1(i).d4((y1d) tLObject, false);
                    nm.h3(xh0Var);
                    return;
                } else if (tL_error != null) {
                    nm.h3(new ya6(i, tL_error, eVar2, m7eVar));
                    return;
                } else {
                    return;
                }
            case 8:
                nm.h3(new xe7(tLObject, (boolean[]) obj3, (ubf) obj2, this.b, (bqd) obj, (byte) 26));
                return;
            case 9:
                nsa nsaVar = (nsa) obj3;
                xzd xzdVar = (xzd) obj;
                nm.h3(new wj0((ze[]) obj2, (byte) 9));
                int i6 = this.b;
                if (tL_error == null) {
                    mk7.w1(i6).d4((y1d) tLObject, false);
                    return;
                } else {
                    nm.h3(new xma(nsaVar, i6, tL_error, xzdVar, (byte) 2));
                    return;
                }
            default:
                h0e h0eVar = (h0e) obj2;
                vv0 vv0Var = (vv0) obj;
                if (tL_error != null && rh4.r(tL_error.text) && obj3 != null) {
                    rh4.n(i).u(new Object[]{h0eVar, vv0Var}, obj3);
                    return;
                } else {
                    vv0Var.run(tLObject, tL_error);
                    return;
                }
        }
    }

    public vi(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public vi(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public vi(LaunchActivity launchActivity, Uri uri, int i, ze zeVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = zeVar;
    }
}
