package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class qq2 implements qic {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public qq2(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, pxa pxaVar) {
        this.a = (byte) 4;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = str;
        this.e = pxaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        int i = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                e eVar = (e) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                long j = ((TLRPC.Chat) obj2).id;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                boolean T = oe2.T(chat);
                int i2 = this.b;
                if (!T) {
                    qd qdVar = new qd(3, null, eVar.getContext());
                    qdVar.q(250L);
                    ah7.s1(i2).R(eVar.getParentActivity(), chat.id, eVar, new rq2(qdVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = chat.id;
                ah7.s1(i2).Z2(-j2, j, false, booleanValue, new jz(eVar, j2, (byte) 1));
                return;
            case 1:
                p04 p04Var = (p04) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = p04Var.i1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    p04Var.dismiss();
                    u31.g(eVar2, new g9b(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                t46 t46Var = (t46) obj2;
                ((nxa) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    u31 Q = c41.Y().Q(2131624012, 36, qf6.M0(2131749272, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.S() == eVar3 && ygc.t0 == i) {
                    t46Var.run();
                    return;
                } else {
                    u31 Q2 = c41.Y().Q(2131623990, 36, qf6.M0(2131749273, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                pk5 pk5Var = (pk5) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.C1;
                try {
                    pk5Var.run();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                LaunchActivity.Q();
                if (tL_storyAlbum == null) {
                    c41 Y = c41.Y();
                    if (Y != null) {
                        zt2.v(null, 2131744371, Y, 2131624233, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() == ygc.h(launchActivity.P).e()) {
                        z = true;
                    }
                    bundle.putBoolean("my_profile", z);
                } else {
                    bundle.putLong("chat_id", -l.longValue());
                }
                bundle.putInt("open_story_album_id", i);
                launchActivity.t0(new ProfileActivity(bundle, null));
                return;
            case 4:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str2 = (String) obj3;
                pxa pxaVar = (pxa) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    gy7.o(i, tL_starGiftUnique.slug, false);
                    gy7.v(tL_starGiftUnique, qf6.a0(null, null, 2131749573, str2));
                    return;
                }
                c3b.v(i, false).O(tL_starGiftUnique.slug);
                pxaVar.run();
                gy7.v(tL_starGiftUnique, qf6.a0(null, null, 2131749376, str2));
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                zac zacVar = (zac) obj3;
                u87 u87Var = (u87) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (i == photoViewer.P4) {
                    photoViewer.n5 = str3;
                    if (zacVar.r() && zacVar.a(u87Var, photoViewer.n5)) {
                        boolean z2 = photoViewer.m5;
                        r7 r7Var = photoViewer.p0;
                        if (z2) {
                            r7Var.S(20);
                            photoViewer.p0.u(19);
                            return;
                        }
                        r7Var.S(19);
                        photoViewer.p0.u(20);
                        return;
                    }
                    photoViewer.p0.u(19);
                    photoViewer.p0.u(20);
                    return;
                }
                return;
            case 6:
                ur9 ur9Var = (ur9) obj4;
                kl0 kl0Var = (kl0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == ur9Var.J && ur9Var.y == kl0Var) {
                    Editable text = ur9Var.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (wl2 wl2Var : (wl2[]) text.getSpans(0, text.length(), wl2.class)) {
                            text.removeSpan(wl2Var);
                        }
                        wl2[] wl2VarArr = (wl2[]) spannableString.getSpans(0, spannableString.length(), wl2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < wl2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(wl2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(wl2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(wl2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        ur9Var.I = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                x51 x51Var = (x51) obj4;
                Context context = (Context) obj3;
                stb stbVar = (stb) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(x51Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) y51.b(qf6.M0(2131744860, null), new tka(this.b, context, stbVar, savedStarGift, (byte) 4), stbVar, null));
                    x51Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            default:
                DictationAsr.l0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((qic) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public qq2(p04 p04Var, int[] iArr, int i, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = p04Var;
        this.d = iArr;
        this.b = i;
        this.e = arrayList;
    }

    public qq2(nxa nxaVar, e eVar, int i, t46 t46Var) {
        this.a = (byte) 2;
        this.d = nxaVar;
        this.c = eVar;
        this.b = i;
        this.e = t46Var;
    }

    public qq2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public qq2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
