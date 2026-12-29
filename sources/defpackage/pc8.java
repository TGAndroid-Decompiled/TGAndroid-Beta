package defpackage;

import android.graphics.RectF;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class pc8 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public pc8(ax7 ax7Var, Object obj, String str, byte b) {
        this.a = b;
        this.b = ax7Var;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        dc7 dc7Var = null;
        r1 = null;
        r1 = null;
        em1 em1Var = null;
        dc7Var = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                m mVar = (m) this.b;
                mVar.getClass();
                nm.h3(new rm7(mVar, tL_error, tLObject, (String) this.c, (rnd) this.d, (byte) 5));
                return;
            case 1:
                nm.h3(new f57((og8) this.b, tLObject, (TL_stories.StoryItem) this.c, (ubf) this.d, (byte) 20));
                return;
            case 2:
                nm.h3(new f57((hl8) this.b, tLObject, (t9f) this.c, (TLRPC.Photo) this.d, (byte) 24));
                return;
            case 3:
                nm.h3(new rm7((sx8) this.b, tLObject, (l2d) this.c, (osb) this.d, tL_error, (byte) 11));
                return;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                nm.h3(new f57(privacySettingsActivity, (ze) this.c, tLObject, (fpd) this.d, (byte) 28));
                return;
            case 5:
                z09 z09Var = (z09) this.d;
                RectF rectF = ProfileActivity.o7;
                nm.h3(new rm7((ProfileActivity) this.b, tLObject, (a4d) this.c, z09Var, tL_error, (byte) 13));
                return;
            case 6:
                k2d k2dVar = (k2d) this.d;
                RectF rectF2 = ProfileActivity.o7;
                nm.h3(new rm7((ProfileActivity) this.b, tLObject, (String) this.c, k2dVar, tL_error, (byte) 14));
                return;
            case 7:
                osb osbVar = (osb) this.d;
                RectF rectF3 = ProfileActivity.o7;
                nm.h3(new rm7((ProfileActivity) this.b, tLObject, (l2d) this.c, osbVar, tL_error, (byte) 15));
                return;
            case 8:
                nm.h3(new pz8((h19) this.b, tLObject, (t9f) this.c, (TLRPC.Photo) this.d, (byte) 4));
                return;
            case 9:
                nm.h3(new rm7((jb9) this.b, tLObject, (ArrayList) this.c, (x5e) this.d, tL_error, (byte) 18));
                return;
            case 10:
                nm.h3(new rm7((yba) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (k2d) this.d, (byte) 21));
                return;
            case 11:
                nm.h3(new rm7((xea) this.b, tLObject, (fbc) this.c, tL_error, (o7e) this.d, (byte) 23));
                return;
            case 12:
                nm.h3(new pz8((oha) this.b, tLObject, (aha) this.d, (String) this.c, (byte) 17));
                return;
            case 13:
                oha ohaVar = (oha) this.b;
                e eVar = (e) this.c;
                xzd xzdVar = (xzd) this.d;
                if (tL_error == null) {
                    ohaVar.getMessagesController().d4((y1d) tLObject, false);
                    return;
                } else {
                    nm.h3(new wga(ohaVar, tL_error, eVar, xzdVar, (byte) 1));
                    return;
                }
            case 14:
                nm.h3(new tfa((oha) this.b, (String) this.c, (List) this.d, (byte) 1));
                return;
            case 15:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                nm.h3(new pz8((Object) sessionsActivity, (Object) ((ze) this.c), tL_error, (Object) ((isb) this.d), (byte) 21));
                return;
            case 16:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                sessionsActivity2.getClass();
                nm.h3(new pz8((Object) sessionsActivity2, (Object) ((ze) this.c), tL_error, (Object) ((y4d) this.d), (byte) 20));
                return;
            case 17:
                nm.h3(new pz8(tLObject, (boolean[]) this.b, (pv0) this.c, (l2d) this.d));
                return;
            case 18:
                Utilities.d.b(new rm7((ava) this.b, tLObject, tL_error, (HashSet) this.c, (uka) this.d, (byte) 27));
                return;
            case 19:
                v4b v4bVar = (v4b) this.b;
                e21 e21Var = (e21) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (tLObject instanceof y1d) {
                    mk7.w1(v4bVar.a).d4((y1d) tLObject, false);
                    nm.h3(new uka(v4bVar, e21Var, tL_starGiftUnique, (byte) 14));
                    return;
                } else if (tL_error != null) {
                    if (tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                        nm.h3(new l3a(v4bVar, e21Var, Long.parseLong(tL_error.text.substring(26)), (byte) 2));
                        return;
                    } else {
                        nm.h3(new uka(v4bVar, e21Var, tL_error));
                        return;
                    }
                } else {
                    return;
                }
            case 20:
                v4b v4bVar2 = (v4b) this.b;
                ugc ugcVar = (ugc) this.c;
                ze zeVar = (ze) this.d;
                if (tLObject instanceof ifd) {
                    ifd ifdVar = (ifd) tLObject;
                    mk7.w1(v4bVar2.a).o4(ifdVar.users, false);
                    mk7.w1(v4bVar2.a).h4(ifdVar.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < ifdVar.messages.size()) {
                            TLRPC.Message message = ifdVar.messages.get(i);
                            if (message != null && !(message instanceof TLRPC.TL_messageEmpty) && message.id == ugcVar.upgrade_msg_id) {
                                dc7Var = new dc7(v4bVar2.a, message, false, false);
                                dc7Var.b6();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (dc7Var != null) {
                    nm.h3(new uka(v4bVar2, zeVar, dc7Var, (byte) 19));
                    return;
                } else {
                    nm.h3(new ce(zeVar, (byte) 7));
                    return;
                }
            case 21:
                nm.h3(new pz8((v4b) this.b, tLObject, (TL_wallet.nftItem) this.d, (String) this.c, (byte) 29));
                return;
            case 22:
                nm.h3(new rm7((h7b) this.b, tL_error, (kg2) this.c, tLObject, (q7c) this.d, (byte) 29));
                return;
            case 23:
                nm.h3(new g6b((h7b) this.b, tL_error, (nbf) this.c, tLObject, (q7c) this.d));
                return;
            case 24:
                nm.h3(new rm7((h7b) this.b, tL_error, (b15) this.c, tLObject, (q7c) this.d, (byte) 28));
                return;
            case 25:
                ebb ebbVar = (ebb) this.b;
                String str = (String) this.c;
                uy uyVar = (uy) this.d;
                if (tLObject instanceof ztc) {
                    try {
                        JSONObject jSONObject = new JSONObject(((ztc) tLObject).json.data);
                        fbb fbbVar = ebbVar.r;
                        byte b = fbbVar.i;
                        if (fbbVar != ebbVar.x.x) {
                            z = false;
                        }
                        em1Var = sbb.n0(jSONObject, b, z);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof buc) {
                    Toast.makeText(ebbVar.getContext(), ((buc) tLObject).error, 1).show();
                }
                nm.h3(new p1b(ebbVar, em1Var, str, uyVar, (byte) 5));
                return;
            case 26:
                nm.h3(new g6b((meb) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d));
                return;
            case 27:
                nm.h3(new g6b((sjb) this.b, (ze) this.c, tLObject, (abe) this.d, tL_error, (byte) 7));
                return;
            case 28:
                nm.h3(new g6b((ipb) this.b, tLObject, (l2d) this.c, (osb) this.d, tL_error, (byte) 8));
                return;
            default:
                nm.h3(new p1b(tLObject, (wle) this.b, (xle) this.c, (TLRPC.TL_theme) this.d, (byte) 15));
                return;
        }
    }

    public pc8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
