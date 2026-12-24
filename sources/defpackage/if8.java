package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_payments_clearSavedInfo;
import org.telegram.tlgen.TLMethod_phone_discardGroupCall;
import org.telegram.tlgen.TLMethod_stories_editStory;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class if8 implements jlb, vd, vi8, OnFailureListener, bk, kz4, im3, z4b, aqc, CameraView.CameraViewDelegate, Continuation, qh9, xw3, tt9, kq7, r01 {
    public final byte a;
    public final Object b;
    public final Object c;

    public if8(bs8 bs8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 10;
        this.b = bs8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        bs8 bs8Var = (bs8) this.b;
        switch (b) {
            case 9:
                js8 js8Var = bs8Var.a;
                js8Var.f0.a((TLRPC.TL_messageMediaToDo) obj);
                js8Var.finishFragment();
                return;
            default:
                js8 js8Var2 = bs8Var.a;
                js8Var2.f0.a((TLRPC.TL_messageMediaPoll) obj);
                js8Var2.finishFragment();
                return;
        }
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        x49 x49Var = (x49) this.b;
        x49Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        x49Var.g(true);
        int i = x49Var.b;
        int i2 = (j > znc.h(i).e() ? 1 : (j == znc.h(i).e() ? 0 : -1));
        mra mraVar = x49Var.a;
        if (i2 == 0) {
            j41 b0 = j41.b0(mraVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = wi6.M0(2131752862, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            b41 O = b0.O(document, M0, wi6.a0(null, null, 2131752863, j47.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            b41 O2 = j41.b0(mraVar.a).O(tL_starGiftUnique.getDocument(), wi6.M0(2131752860, null), wi6.a0(null, null, 2131752861, qi3.r(i, j)));
            O2.s = false;
            O2.j();
        }
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            launchActivity.w0.c(true);
        }
    }

    @Override
    public final void b(Canvas canvas) {
        View view = (View) this.c;
        zv9 zv9Var = ((tv9) this.b).Z;
        AtomicReference atomicReference = zv9Var.E;
        StaticLayout staticLayout = zv9Var.b;
        ArrayList arrayList = zv9Var.x;
        d1b.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        bn.drawAnimatedEmojis(canvas, zv9Var.b, zv9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(zlb zlbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, ijb ijbVar, mcb mcbVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                vg8 vg8Var = (vg8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TLMethod_stories_editStory tLMethod_stories_editStory = new TLMethod_stories_editStory();
                tLMethod_stories_editStory.peer = pk7.u1(vg8Var.d2).l1(storyItem.dialogId);
                tLMethod_stories_editStory.id = storyItem.id;
                tLMethod_stories_editStory.flags |= 4;
                tLMethod_stories_editStory.privacy_rules = zlbVar.b;
                ConnectionsManager.getInstance(vg8Var.d2).sendRequest(tLMethod_stories_editStory, new fv0(vg8Var, ijbVar, storyItem, zlbVar, (byte) 15));
                return;
            default:
                qg8 qg8Var = (qg8) obj2;
                bmb bmbVar = (bmb) obj;
                vg8 vg8Var2 = qg8Var.x;
                ug8 ug8Var = vg8Var2.p1;
                TL_stories.StoryItem storyItem2 = ug8Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    pk7.u1(vg8Var2.d2).Q1().r0(vg8Var2.c1, vg8Var2.W0, z3, null);
                }
                TL_stories.StoryItem storyItem3 = ug8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(vg8Var2.d2).sendRequest(togglegroupcallsettings, new ze7(qg8Var, bmbVar, (byte) 10));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void cancel() {
        ((k2a) this.b).b.removeCallbacks((d2a) this.c);
    }

    public final File d() {
        byte b = this.a;
        Object obj = this.c;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        switch (b) {
            case 5:
                Drawable[] drawableArr = PhotoViewer.f9;
                uf4.I(photoViewer.U);
                return uf4.M((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                uf4.I(photoViewer.U);
                return uf4.P((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        jk jkVar;
        go9 go9Var = (go9) this.b;
        fo9 fo9Var = (fo9) this.c;
        ykc G = go9Var.d2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && go9Var.c2 && !pk7.u1(go9Var.a).n4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, go9Var.H0, go9Var.getContext());
                    alertDialog$Builder.a.S = wi6.M0(2131749692, null);
                    alertDialog$Builder.a.U = wi6.M0(2131749693, null);
                    o40.v(null, 2131747424, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        if (l38.p(tL_starGiftUnique)) {
                            if (!go9Var.W1) {
                                if (!pk7.u1(go9Var.a).n4.B0.f) {
                                    go9Var.dismiss();
                                    y2b y2bVar = go9Var.Y1;
                                    if (y2bVar != null) {
                                        y2bVar.run();
                                        return;
                                    }
                                    return;
                                }
                                de deVar = new de(3, null, go9Var.getContext());
                                cqc[] cqcVarArr = new cqc[1];
                                Context context = go9Var.getContext();
                                int i2 = go9Var.a;
                                k0c k0cVar = go9Var.H0;
                                l38.d(context, i2, tL_starGiftUnique, 0L, null, true, k0cVar, new co9(go9Var, deVar, (byte) 0), new j41(go9Var.c, k0cVar), new do9(go9Var, cqcVarArr, tL_starGiftUnique), new do9(go9Var, tL_starGiftUnique, cqcVarArr), new j69(cqcVarArr, (byte) 19), go9Var.X1);
                                return;
                            }
                            return;
                        }
                        de deVar2 = new de(3, null, go9Var.getContext());
                        deVar2.r(400L);
                        long e = znc.h(go9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            jkVar = jk.b;
                        } else {
                            jkVar = jk.a;
                        }
                        jk jkVar2 = jkVar;
                        a9b.u(go9Var.a, jkVar2).E(tL_starGiftUnique, e, null, true, new od8(go9Var, deVar2, jkVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = fo9Var.c.l;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size) {
                            Object obj2 = arrayList.get(i3);
                            i3++;
                            savedStarGift = (TL_stars.SavedStarGift) obj2;
                            if (savedStarGift.gift == starGift) {
                                break;
                            }
                        } else {
                            savedStarGift = null;
                            break;
                        }
                    }
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(go9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(go9Var.getContext());
                        alertDialog$Builder2.a.S = wi6.M0(2131749652, null);
                        alertDialog$Builder2.a.U = bm.W2(wi6.a0(null, null, 2131749653, wi6.x(savedStarGift.can_craft_at, true)));
                        o40.v(null, 2131747424, alertDialog$Builder2, null);
                        return;
                    }
                }
                go9Var.Z1.a(starGift);
                go9Var.dismiss();
            }
        }
    }

    @Override
    public final void h(int i, int i2) {
        ui8 ui8Var = (ui8) this.b;
        ke7 ke7Var = ui8Var.e;
        ((vi8) this.c).h(i, i2);
        TextView textView = ui8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = ui8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            ui8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(ui8Var.a, property, 0.0f));
            ui8Var.d.setDuration(250L);
            ui8Var.d.setInterpolator(new DecelerateInterpolator());
            ui8Var.d.addListener(new t58(ui8Var, (byte) 10));
            ui8Var.d.start();
            return;
        }
        bm.r(ke7Var);
        bm.h3(ke7Var, 1000L);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        a59 a59Var = (a59) this.b;
        l61 l61Var = (l61) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((ykc) obj).H).gift.id;
        if (a59Var.h1 == j) {
            a59Var.h1 = 0L;
            j = 0;
        } else {
            a59Var.h1 = j;
        }
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        l61Var.setEnabled(z);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof vd8) {
                    vd8 vd8Var = (vd8) childAt;
                    if (a59Var.h1 == vd8Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    vd8Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final Object k(Object obj) {
        fw8 fw8Var = (fw8) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((gw8) this.b).d.n;
        premiumPreviewFragment.o0.d(0, 0.0f, 0, fw8Var.getMeasuredWidth(), -fw8Var.getTier().h, premiumPreviewFragment.P);
        return premiumPreviewFragment.o0.f;
    }

    @Override
    public final void onCameraInit() {
        ka9 ka9Var = (ka9) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!ka9Var.W && !ka9Var.i0 && !ka9Var.m0) {
            ka9Var.i0 = true;
            ka9Var.h0.postDelayed(ka9Var.z0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        dk8 dk8Var = (dk8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        dk8Var.D0 = false;
        zf4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof fo7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && dk8Var.isAttachedToWindow()) {
            bm.h3(new b08(dk8Var, bitmap, (byte) 26), 2000L);
        } else {
            dk8Var.E0 = true;
        }
    }

    @Override
    public final void p() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 24:
                ((bq9) obj2).i();
                ((aq9) obj).s2();
                return;
            default:
                qw9 qw9Var = (qw9) obj2;
                tw9 tw9Var = (tw9) obj;
                TL_iv.pageTableCell pagetablecell = tw9Var.b;
                if (pagetablecell != null) {
                    pvb.d(pagetablecell, tw9Var.a.getText());
                }
                ps9 ps9Var = qw9Var.F;
                if (ps9Var != null && qw9Var.a != null) {
                    ps9Var.a.e4();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        mw8 mw8Var = (mw8) this.b;
        String str = (String) this.c;
        mw8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((dn7) arrayList.get(i3)).a;
            mw8Var.n1.getSendMessagesHelper().q0(nia.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        om3Var.finishFragment();
        fo0.h(j);
        return true;
    }

    @Override
    public final void run(long j) {
        TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
        tL_inlineButtonTypeUserProfile.user_id = j;
        ((et9) this.b).a((String) this.c, tL_inlineButtonTypeUserProfile);
    }

    @Override
    public final boolean t(om3 om3Var) {
        return false;
    }

    @Override
    public final Object then(Task task) {
        fn4 fn4Var = (fn4) this.b;
        String str = (String) this.c;
        synchronized (fn4Var) {
            ((pt) fn4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final void u(de deVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                qg8 qg8Var = (qg8) obj2;
                eh6 eh6Var = ((qob) obj).B0;
                if (eh6Var != null) {
                    if (!eh6Var.w) {
                        TLMethod_phone_discardGroupCall tLMethod_phone_discardGroupCall = new TLMethod_phone_discardGroupCall();
                        tLMethod_phone_discardGroupCall.call = eh6Var.f;
                        ConnectionsManager.getInstance(eh6Var.e).sendRequest(tLMethod_phone_discardGroupCall, new bh6(eh6Var, (byte) 2));
                        eh6Var.h();
                        return;
                    }
                    return;
                }
                qg8Var.x.o0();
                return;
            case 7:
                PhotoViewer photoViewer = ((pl8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.k2((ArrayList) obj);
                return;
            case 8:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((pl8) obj2).b;
                qn8 qn8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.Z6;
                ArrayList arrayList3 = photoViewer2.c7;
                ArrayList arrayList4 = photoViewer2.X6;
                ArrayList arrayList5 = photoViewer2.d7;
                ArrayList arrayList6 = photoViewer2.e7;
                if (!qn8Var.N()) {
                    photoViewer2.C(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.O4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        fc7 fc7Var = (fc7) arrayList4.get(photoViewer2.O4);
                        if (fc7Var.z4()) {
                            photoViewer2.C(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(fc7Var.i1()));
                            }
                            if (qi3.B(fc7.E0(fc7Var.k)) && fc7Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(fc7Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = pk7.u1(photoViewer2.U).a1(Integer.valueOf((int) (fc7.E0(fc7Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            pk7 u1 = pk7.u1(photoViewer2.U);
                            long E0 = fc7.E0(fc7Var.k);
                            int M1 = fc7.M1(fc7Var.k);
                            boolean z = zArr[0];
                            if (fc7Var.r1) {
                                i2 = 1;
                            } else {
                                if (fc7.n5(fc7Var.k)) {
                                    i3 = 9;
                                } else if (fc7.k4(fc7Var.k)) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            u1.X(arrayList7, arrayList, encryptedChat, E0, M1, z, i2);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (!arrayList6.isEmpty()) {
                    int i6 = photoViewer2.O4;
                    if (i6 >= 0 && i6 < arrayList6.size()) {
                        TLRPC.Message message = (TLRPC.Message) arrayList3.get(photoViewer2.O4);
                        if (message != null) {
                            ArrayList arrayList9 = new ArrayList();
                            arrayList9.add(Integer.valueOf(message.id));
                            pk7.u1(photoViewer2.U).X(arrayList9, null, null, fc7.E0(message), message.quick_reply_shortcut_id, true, 0);
                            xw7.f(photoViewer2.U).k(42, new Object[0]);
                        }
                        if (photoViewer2.M0()) {
                            int i7 = (photoViewer2.y5 > 0L ? 1 : (photoViewer2.y5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.U;
                            if (i7 > 0) {
                                pk7.u1(i8).j0(null);
                            } else {
                                pk7.u1(i8).z(-photoViewer2.y5, null, null, null, null, 0.0d, null, null, null, null);
                            }
                            photoViewer2.C(false, false);
                            return;
                        }
                        TLRPC.Photo photo = (TLRPC.Photo) arrayList6.get(photoViewer2.O4);
                        if (photo != null) {
                            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                            tL_inputPhoto.id = photo.id;
                            tL_inputPhoto.access_hash = photo.access_hash;
                            byte[] bArr = photo.file_reference;
                            tL_inputPhoto.file_reference = bArr;
                            if (bArr == null) {
                                tL_inputPhoto.file_reference = new byte[0];
                            }
                            if (photoViewer2.y5 > 0) {
                                pk7.u1(photoViewer2.U).j0(tL_inputPhoto);
                            }
                            en7 a0 = en7.a0(photoViewer2.U);
                            a0.a.b(new il7(a0, photoViewer2.y5, photo.id, (byte) 0));
                            arrayList2.remove(photoViewer2.O4);
                            photoViewer2.b7.remove(photoViewer2.O4);
                            photoViewer2.a7.remove(photoViewer2.O4);
                            arrayList3.remove(photoViewer2.O4);
                            arrayList6.remove(photoViewer2.O4);
                            if (arrayList2.isEmpty()) {
                                photoViewer2.C(false, false);
                            } else {
                                int i9 = photoViewer2.O4;
                                if (i9 >= arrayList6.size()) {
                                    i9 = arrayList6.size() - 1;
                                }
                                photoViewer2.O4 = -1;
                                photoViewer2.L1(i9);
                            }
                            if (message == null) {
                                xw7.f(photoViewer2.U).k(42, new Object[0]);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } else if (!arrayList5.isEmpty() && photoViewer2.d != null) {
                    arrayList5.remove(photoViewer2.O4);
                    photoViewer2.d.A(photoViewer2.O4);
                    if (arrayList5.isEmpty()) {
                        photoViewer2.C(false, false);
                        return;
                    }
                    int i10 = photoViewer2.O4;
                    if (i10 >= arrayList5.size()) {
                        i10 = arrayList5.size() - 1;
                    }
                    photoViewer2.O4 = -1;
                    photoViewer2.L1(i10);
                    return;
                } else {
                    return;
                }
            case 13:
                ((PrivacyControlActivity) obj2).y0();
                ((SharedPreferences) obj).edit().putBoolean("privacyAlertShowed", true).commit();
                return;
            case 14:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                TLMethod_payments_clearSavedInfo tLMethod_payments_clearSavedInfo = new TLMethod_payments_clearSavedInfo();
                boolean[] zArr2 = privacySettingsActivity.a0;
                tLMethod_payments_clearSavedInfo.credentials = zArr2[1];
                tLMethod_payments_clearSavedInfo.info = zArr2[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod_payments_clearSavedInfo, new ze7(privacySettingsActivity, (kxb) obj, (byte) 14));
                return;
            case 15:
                RectF rectF = ProfileActivity.g7;
                ((ProfileActivity) obj2).K2((dj2[]) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((t19) obj2).b;
                RectF rectF2 = ProfileActivity.g7;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.m4(false, false);
                return;
        }
    }

    @Override
    public final boolean v(View view) {
        return false;
    }

    public if8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void s(View view, float f, float f2) {
    }
}
