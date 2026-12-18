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
public final class ps2 implements yvc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ps2(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, String str, k9b k9bVar) {
        this.a = (byte) 4;
        this.b = i;
        this.c = tL_starGiftUnique;
        this.d = str;
        this.e = k9bVar;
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
                boolean T = dg2.T(chat);
                int i2 = this.b;
                if (!T) {
                    ee eeVar = new ee(3, null, eVar.getContext());
                    eeVar.r(250L);
                    ep7.s1(i2).R(eVar.getParentActivity(), chat.id, eVar, new qs2(eeVar, eVar, i2, j, booleanValue), null);
                    return;
                }
                long j2 = chat.id;
                ep7.s1(i2).Z2(-j2, j, false, booleanValue, new zz(eVar, j2, (byte) 1));
                return;
            case 1:
                h44 h44Var = (h44) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                e eVar2 = h44Var.l1;
                iArr[0] = iArr[0] + 1;
                if (((Boolean) obj).booleanValue()) {
                    iArr[1] = iArr[1] + 1;
                }
                if (iArr[0] == i && iArr[1] > 0) {
                    h44Var.dismiss();
                    w41.g(eVar2, new elb(eVar2.getFragmentView().getContext(), (TLObject) arrayList.get(0), iArr[1], 2, null, eVar2.getResourceProvider()), 1500).j();
                    return;
                }
                return;
            case 2:
                e eVar3 = (e) obj4;
                x78 x78Var = (x78) obj2;
                ((yvc) obj3).a(Boolean.FALSE);
                if (!((Boolean) obj).booleanValue()) {
                    w41 Q = d51.Y().Q(2131624012, 36, on6.M0(2131749211, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                } else if (LaunchActivity.S() == eVar3 && ztc.w0 == i) {
                    x78Var.run();
                    return;
                } else {
                    w41 Q2 = d51.Y().Q(2131623990, 36, on6.M0(2131749212, null));
                    Q2.j = 5000;
                    Q2.j();
                    return;
                }
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                xb6 xb6Var = (xb6) obj3;
                Long l = (Long) obj2;
                TL_stories.TL_storyAlbum tL_storyAlbum = (TL_stories.TL_storyAlbum) obj;
                String str = LaunchActivity.G1;
                try {
                    xb6Var.run();
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                LaunchActivity.Q();
                if (tL_storyAlbum == null) {
                    d51 Y = d51.Y();
                    if (Y != null) {
                        xv2.v(null, 2131744254, Y, 2131624247, 36);
                        return;
                    }
                    return;
                }
                Bundle bundle = new Bundle();
                if (l.longValue() > 0) {
                    bundle.putLong("user_id", l.longValue());
                    if (l.longValue() == ztc.h(launchActivity.S).e()) {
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
                k9b k9bVar = (k9b) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    j88.q(i, tL_starGiftUnique.slug, false);
                    j88.x(tL_starGiftUnique, on6.a0(null, null, 2131749527, str2), null);
                    return;
                }
                afb.v(i, false).O(tL_starGiftUnique.slug);
                k9bVar.run();
                j88.x(tL_starGiftUnique, on6.a0(null, null, 2131749327, str2), null);
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                boc bocVar = (boc) obj3;
                ug7 ug7Var = (ug7) obj2;
                String str3 = (String) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (i == photoViewer.S4) {
                    photoViewer.q5 = str3;
                    if (bocVar.s() && bocVar.b(ug7Var, photoViewer.q5)) {
                        boolean z2 = photoViewer.p5;
                        t7 t7Var = photoViewer.s0;
                        if (z2) {
                            t7Var.S(20);
                            photoViewer.s0.u(19);
                            return;
                        }
                        t7Var.S(19);
                        photoViewer.s0.u(20);
                        return;
                    }
                    photoViewer.s0.u(19);
                    photoViewer.s0.u(20);
                    return;
                }
                return;
            case 6:
                g2a g2aVar = (g2a) obj4;
                mm0 mm0Var = (mm0) obj3;
                String str4 = (String) obj2;
                SpannableString spannableString = (SpannableString) obj;
                if (i == g2aVar.M && g2aVar.y == mm0Var) {
                    Editable text = g2aVar.f.getText();
                    if (TextUtils.equals(str4, text)) {
                        for (tn2 tn2Var : (tn2[]) text.getSpans(0, text.length(), tn2.class)) {
                            text.removeSpan(tn2Var);
                        }
                        tn2[] tn2VarArr = (tn2[]) spannableString.getSpans(0, spannableString.length(), tn2.class);
                        int length = text.length();
                        for (int i3 = 0; i3 < tn2VarArr.length; i3++) {
                            int spanStart = spannableString.getSpanStart(tn2VarArr[i3]);
                            int spanEnd = spannableString.getSpanEnd(tn2VarArr[i3]);
                            if (spanStart >= 0 && spanEnd <= length && spanStart < spanEnd) {
                                text.setSpan(tn2VarArr[i3], spanStart, spanEnd, 33);
                            }
                        }
                        g2aVar.L = str4;
                        return;
                    }
                    return;
                }
                return;
            case 7:
                b71 b71Var = (b71) obj4;
                Context context = (Context) obj3;
                f6c f6cVar = (f6c) obj2;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                if (savedStarGift != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b71Var.getText());
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) c71.b(on6.M0(2131744743, null), new qta(this.b, context, f6cVar, savedStarGift, (byte) 7), f6cVar, null));
                    b71Var.setText(spannableStringBuilder);
                    return;
                }
                return;
            default:
                DictationAsr.u0((String) obj4, ((String[]) obj3)[((Integer) obj).intValue()]);
                ((yvc) obj2).a(Integer.valueOf(i));
                return;
        }
    }

    public ps2(h44 h44Var, int[] iArr, int i, ArrayList arrayList) {
        this.a = (byte) 1;
        this.c = h44Var;
        this.d = iArr;
        this.b = i;
        this.e = arrayList;
    }

    public ps2(yvc yvcVar, e eVar, int i, x78 x78Var) {
        this.a = (byte) 2;
        this.d = yvcVar;
        this.c = eVar;
        this.b = i;
        this.e = x78Var;
    }

    public ps2(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public ps2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
