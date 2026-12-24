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
public final class ir2 implements cqc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ir2(cqc cqcVar, e eVar, int i, z28 z28Var) {
        this.a = (byte) 2;
        this.d = cqcVar;
        this.c = eVar;
        this.b = i;
        this.e = z28Var;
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
                boolean T = bf2.T(chat);
                int i2 = this.b;
                if (!T) {
                    de deVar = new de(3, null, eVar.getContext());
                    deVar.r(250L);
                    pk7.u1(i2).R(eVar.getParentActivity(), chat.id, eVar, new jr2(deVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = chat.id;
                pk7.u1(i2).a3(-j2, j, false, booleanValue, new uz(eVar, j2, (byte) 1));
                return;
            case 1:
                l14 l14Var = (l14) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = l14Var.i1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    l14Var.dismiss();
                    b41.g(eVar2, new hfb(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                z28 z28Var = (z28) obj2;
                ((cqc) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    b41 Q = j41.Y().Q(2131624012, 36, wi6.M0(2131749198, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.T() == eVar3 && znc.t0 == i) {
                    z28Var.run();
                    return;
                } else {
                    b41 Q2 = j41.Y().Q(2131623990, 36, wi6.M0(2131749199, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                n86 n86Var = (n86) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.G1;
                try {
                    n86Var.run();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                LaunchActivity.R();
                if (tL_storyAlbum == null) {
                    j41 Y = j41.Y();
                    if (Y != null) {
                        xu2.u(null, 2131744211, Y, 2131624235, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() == znc.h(launchActivity.P).e()) {
                        z = true;
                    }
                    bundle.putBoolean("my_profile", z);
                } else {
                    bundle.putLong("chat_id", -l.longValue());
                }
                bundle.putInt("open_story_album_id", i);
                launchActivity.u0(new ProfileActivity(bundle, null));
                return;
            case 4:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj4;
                String str2 = (String) obj3;
                n3b n3bVar = (n3b) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    l38.q(i, tL_starGiftUnique.slug, false);
                    l38.x(tL_starGiftUnique, wi6.a0(null, null, 2131749514, str2), null);
                    return;
                }
                a9b.v(i, false).O(tL_starGiftUnique.slug);
                n3bVar.run();
                l38.x(tL_starGiftUnique, wi6.a0(null, null, 2131749314, str2), null);
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                aic aicVar = (aic) obj3;
                fc7 fc7Var = (fc7) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (i == photoViewer.P4) {
                    photoViewer.n5 = str3;
                    if (aicVar.s() && aicVar.b(fc7Var, photoViewer.n5)) {
                        boolean z2 = photoViewer.m5;
                        t7 t7Var = photoViewer.p0;
                        if (z2) {
                            t7Var.S(20);
                            photoViewer.p0.u(19);
                            return;
                        }
                        t7Var.S(19);
                        photoViewer.p0.u(20);
                        return;
                    }
                    photoViewer.p0.u(19);
                    photoViewer.p0.u(20);
                    return;
                }
                return;
            case 6:
                dx9 dx9Var = (dx9) obj4;
                vl0 vl0Var = (vl0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == dx9Var.J && dx9Var.y == vl0Var) {
                    Editable text = dx9Var.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (pm2 pm2Var : (pm2[]) text.getSpans(0, text.length(), pm2.class)) {
                            text.removeSpan(pm2Var);
                        }
                        pm2[] pm2VarArr = (pm2[]) spannableString.getSpans(0, spannableString.length(), pm2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < pm2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(pm2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(pm2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(pm2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        dx9Var.I = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                o6b o6bVar = (o6b) obj4;
                dv7 dv7Var = (dv7) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    o6bVar.u2();
                    dv7Var.a(Boolean.FALSE);
                    return;
                }
                bm.h3(new cr1(tL_starGiftUnique2.slug, this.b, new co9(o6bVar, dv7Var, (byte) 17), 0, (byte) 12), o6b.B3[0]);
                return;
            case 8:
                o6b o6bVar2 = (o6b) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                dv7 dv7Var2 = (dv7) obj2;
                if (((Boolean) obj).booleanValue()) {
                    o6bVar2.g2(arrayList2, i + 1, dv7Var2);
                    return;
                }
                return;
            case 9:
                h61 h61Var = (h61) obj4;
                Context context = (Context) obj3;
                k0c k0cVar = (k0c) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(h61Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) i61.b(wi6.M0(2131744700, null), new aqa(this.b, context, k0cVar, savedStarGift, (byte) 6), k0cVar, null));
                    h61Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            case 10:
                k28 k28Var = (k28) obj3;
                h95 h95Var = (h95) obj2;
                cqc cqcVar = (cqc) obj;
                if (fpc.c(i, (String) obj4)) {
                    k28Var.dismiss();
                    cqcVar.a(null);
                    return;
                }
                cqcVar.a(h95Var);
                return;
            default:
                DictationAsr.F0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((cqc) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public ir2(ry0 ry0Var, Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = ry0Var;
        this.d = obj;
        this.b = i;
        this.e = obj2;
    }

    public ir2(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public ir2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public ir2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
