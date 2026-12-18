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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class kk8 implements crb, wd, wn8, OnFailureListener, ck, h35, vo3, zab, wvc, CameraView.CameraViewDelegate, Continuation, qm9, jz3, wy9, dv7, k11 {
    public final byte a;
    public final Object b;
    public final Object c;

    public kk8(cx8 cx8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 10;
        this.b = cx8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        cx8 cx8Var = (cx8) this.b;
        switch (b) {
            case 9:
                kx8 kx8Var = cx8Var.a;
                kx8Var.i0.a((TLRPC.TL_messageMediaToDo) obj);
                kx8Var.finishFragment();
                return;
            default:
                kx8 kx8Var2 = cx8Var.a;
                kx8Var2.i0.a((TLRPC.TL_messageMediaPoll) obj);
                kx8Var2.finishFragment();
                return;
        }
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        aa9 aa9Var = (aa9) this.b;
        aa9Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        aa9Var.g(true);
        int i = aa9Var.b;
        int i2 = (j > ztc.h(i).e() ? 1 : (j == ztc.h(i).e() ? 0 : -1));
        mxa mxaVar = aa9Var.a;
        if (i2 == 0) {
            d51 b0 = d51.b0(mxaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = on6.M0(2131752862, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            w41 O = b0.O(document, M0, on6.a0(null, null, 2131752863, ny6.k(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            w41 O2 = d51.b0(mxaVar.a).O(tL_starGiftUnique.getDocument(), on6.M0(2131752860, null), on6.a0(null, null, 2131752861, gl3.r(i, j)));
            O2.s = false;
            O2.j();
        }
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            launchActivity.z0.c(true);
        }
    }

    @Override
    public final void b(Canvas canvas) {
        View view = (View) this.c;
        c1a c1aVar = ((v0a) this.b).c0;
        AtomicReference atomicReference = c1aVar.H;
        StaticLayout staticLayout = c1aVar.b;
        ArrayList arrayList = c1aVar.x;
        b7b.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        cn.drawAnimatedEmojis(canvas, c1aVar.b, c1aVar.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(srb srbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, hob hobVar, ibb ibbVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                xl8 xl8Var = (xl8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.peer = ep7.s1(xl8Var.g2).j1(storyItem.dialogId);
                tL_stories_editStory.id = storyItem.id;
                tL_stories_editStory.flags |= 4;
                tL_stories_editStory.privacy_rules = srbVar.b;
                ConnectionsManager.getInstance(xl8Var.g2).sendRequest(tL_stories_editStory, new xv0(xl8Var, hobVar, storyItem, srbVar, (byte) 15));
                return;
            default:
                sl8 sl8Var = (sl8) obj2;
                urb urbVar = (urb) obj;
                xl8 xl8Var2 = sl8Var.x;
                wl8 wl8Var = xl8Var2.s1;
                TL_stories.StoryItem storyItem2 = wl8Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    ep7.s1(xl8Var2.g2).O1().r0(xl8Var2.f1, xl8Var2.Z0, z3, null);
                }
                TL_stories.StoryItem storyItem3 = wl8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(xl8Var2.g2).sendRequest(togglegroupcallsettings, new ym7(sl8Var, urbVar, (byte) 8));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void cancel() {
        ((d8a) this.b).b.removeCallbacks((w7a) this.c);
    }

    public final File d() {
        byte b = this.a;
        Object obj = this.c;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        switch (b) {
            case 5:
                Drawable[] drawableArr = PhotoViewer.i9;
                kj4.H(photoViewer.X);
                return kj4.L((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                kj4.H(photoViewer.X);
                return kj4.O((TLRPC.Message) obj, false, true);
        }
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        kk kkVar;
        ht9 ht9Var = (ht9) this.b;
        gt9 gt9Var = (gt9) this.c;
        zqc G = ht9Var.g2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && ht9Var.f2 && !ep7.s1(ht9Var.a).q4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ht9Var.K0, ht9Var.getContext());
                    alertDialog$Builder.a.V = on6.M0(2131749705, null);
                    alertDialog$Builder.a.X = on6.M0(2131749706, null);
                    y40.v(null, 2131747437, alertDialog$Builder, null);
                    return;
                }
                if (z) {
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                        if (j88.p(tL_starGiftUnique)) {
                            if (!ht9Var.Z1) {
                                if (!ep7.s1(ht9Var.a).q4.x0.f) {
                                    ht9Var.dismiss();
                                    u8b u8bVar = ht9Var.b2;
                                    if (u8bVar != null) {
                                        u8bVar.run();
                                        return;
                                    }
                                    return;
                                }
                                ee eeVar = new ee(3, null, ht9Var.getContext());
                                yvc[] yvcVarArr = new yvc[1];
                                Context context = ht9Var.getContext();
                                int i2 = ht9Var.a;
                                f6c f6cVar = ht9Var.K0;
                                j88.d(context, i2, tL_starGiftUnique, 0L, null, true, f6cVar, new cd5(ht9Var, eeVar, (byte) 28), new d51(ht9Var.c, f6cVar), new et9(ht9Var, yvcVarArr, tL_starGiftUnique), new et9(ht9Var, tL_starGiftUnique, yvcVarArr), new bb9(yvcVarArr, (byte) 21), ht9Var.a2);
                                return;
                            }
                            return;
                        }
                        ee eeVar2 = new ee(3, null, ht9Var.getContext());
                        eeVar2.r(400L);
                        long e = ztc.h(ht9Var.a).e();
                        if (tL_starGiftUnique.resale_ton_only) {
                            kkVar = kk.b;
                        } else {
                            kkVar = kk.a;
                        }
                        kk kkVar2 = kkVar;
                        afb.u(ht9Var.a, kkVar2).E(tL_starGiftUnique, e, null, true, new qi8(ht9Var, eeVar2, kkVar2, tL_starGiftUnique, e));
                        return;
                    }
                } else {
                    ArrayList arrayList = gt9Var.b.l;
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
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(ht9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ht9Var.getContext());
                        alertDialog$Builder2.a.V = on6.M0(2131749665, null);
                        alertDialog$Builder2.a.X = cm.V2(on6.a0(null, null, 2131749666, on6.x(savedStarGift.can_craft_at, true)));
                        y40.v(null, 2131747437, alertDialog$Builder2, null);
                        return;
                    }
                }
                ht9Var.c2.a(starGift);
                ht9Var.dismiss();
            }
        }
    }

    @Override
    public final void h(int i, int i2) {
        vn8 vn8Var = (vn8) this.b;
        zi7 zi7Var = vn8Var.e;
        ((wn8) this.c).h(i, i2);
        TextView textView = vn8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() == null) {
            AnimatorSet animatorSet = vn8Var.d;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            textView.setTag(1);
            AnimatorSet animatorSet2 = new AnimatorSet();
            vn8Var.d = animatorSet2;
            Property property = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(vn8Var.a, property, 0.0f));
            vn8Var.d.setDuration(250L);
            vn8Var.d.setInterpolator(new DecelerateInterpolator());
            vn8Var.d.addListener(new ra8(vn8Var, (byte) 10));
            vn8Var.d.start();
            return;
        }
        cm.r(zi7Var);
        cm.g3(zi7Var, 1000L);
    }

    @Override
    public final void i() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 24:
                ((dv9) obj2).i();
                ((cv9) obj).Z1();
                return;
            default:
                t1a t1aVar = (t1a) obj2;
                w1a w1aVar = (w1a) obj;
                TL_iv.pageTableCell pagetablecell = w1aVar.b;
                if (pagetablecell != null) {
                    k1c.d(pagetablecell, w1aVar.a.getText());
                }
                rx9 rx9Var = t1aVar.I;
                if (rx9Var != null && t1aVar.a != null) {
                    rx9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        boolean z;
        boolean z2;
        da9 da9Var = (da9) this.b;
        f71 f71Var = (f71) this.c;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        long j = ((TL_stars.SavedStarGift) ((zqc) obj).H).gift.id;
        if (da9Var.k1 == j) {
            da9Var.k1 = 0L;
            j = 0;
        } else {
            da9Var.k1 = j;
        }
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        f71Var.setEnabled(z);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof xi8) {
                    xi8 xi8Var = (xi8) childAt;
                    if (da9Var.k1 == xi8Var.getGiftId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    xi8Var.b(z2, true);
                }
            }
        }
    }

    @Override
    public final Object m(Object obj) {
        g19 g19Var = (g19) this.c;
        Void r8 = (Void) obj;
        PremiumPreviewFragment premiumPreviewFragment = ((h19) this.b).d.n;
        premiumPreviewFragment.r0.d(0, 0.0f, 0, g19Var.getMeasuredWidth(), -g19Var.getTier().h, premiumPreviewFragment.S);
        return premiumPreviewFragment.r0.f;
    }

    @Override
    public final void onCameraInit() {
        jf9 jf9Var = (jf9) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (!jf9Var.c0 && !jf9Var.l0 && !jf9Var.p0) {
            jf9Var.l0 = true;
            jf9Var.k0.postDelayed(jf9Var.C0, 150L);
        }
    }

    @Override
    public final void onFailure(Exception exc) {
        ep8 ep8Var = (ep8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        ep8Var.G0 = false;
        pj4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof us7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && ep8Var.isAttachedToWindow()) {
            cm.g3(new ik8(ep8Var, bitmap, (byte) 3), 2000L);
        } else {
            ep8Var.H0 = true;
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                sl8 sl8Var = (sl8) obj2;
                wl6 wl6Var = ((kub) obj).E0;
                if (wl6Var != null) {
                    if (!wl6Var.w) {
                        TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                        discardgroupcall.call = wl6Var.f;
                        ConnectionsManager.getInstance(wl6Var.e).sendRequest(discardgroupcall, new tl6(wl6Var, (byte) 2));
                        wl6Var.h();
                        return;
                    }
                    return;
                }
                sl8Var.x.o0();
                return;
            case 7:
                PhotoViewer photoViewer = ((pq8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.j2((ArrayList) obj);
                return;
            case 8:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((pq8) obj2).b;
                ps8 ps8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.c7;
                ArrayList arrayList3 = photoViewer2.f7;
                ArrayList arrayList4 = photoViewer2.a7;
                ArrayList arrayList5 = photoViewer2.g7;
                ArrayList arrayList6 = photoViewer2.h7;
                if (!ps8Var.N()) {
                    photoViewer2.A(false, false);
                    return;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.R4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        ug7 ug7Var = (ug7) arrayList4.get(photoViewer2.R4);
                        if (ug7Var.u4()) {
                            photoViewer2.A(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(ug7Var.f1()));
                            }
                            if (gl3.B(ug7.B0(ug7Var.k)) && ug7Var.k.random_id != 0) {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(ug7Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = ep7.s1(photoViewer2.X).a1(Integer.valueOf((int) (ug7.B0(ug7Var.k) & 4294967295L)));
                            } else {
                                arrayList = null;
                                encryptedChat = null;
                            }
                            ep7 s1 = ep7.s1(photoViewer2.X);
                            long B0 = ug7.B0(ug7Var.k);
                            int J1 = ug7.J1(ug7Var.k);
                            boolean z = zArr[0];
                            if (ug7Var.r1) {
                                i2 = 1;
                            } else {
                                if (ug7.i5(ug7Var.k)) {
                                    i3 = 9;
                                } else if (ug7.f4(ug7Var.k)) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            s1.X(arrayList7, arrayList, encryptedChat, B0, J1, z, i2);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (!arrayList6.isEmpty()) {
                    int i6 = photoViewer2.R4;
                    if (i6 >= 0 && i6 < arrayList6.size()) {
                        TLRPC.Message message = (TLRPC.Message) arrayList3.get(photoViewer2.R4);
                        if (message != null) {
                            ArrayList arrayList9 = new ArrayList();
                            arrayList9.add(Integer.valueOf(message.id));
                            ep7.s1(photoViewer2.X).X(arrayList9, null, null, ug7.B0(message), message.quick_reply_shortcut_id, true, 0);
                            v18.f(photoViewer2.X).k(42, new Object[0]);
                        }
                        if (photoViewer2.L0()) {
                            int i7 = (photoViewer2.B5 > 0L ? 1 : (photoViewer2.B5 == 0L ? 0 : -1));
                            int i8 = photoViewer2.X;
                            if (i7 > 0) {
                                ep7.s1(i8).j0(null);
                            } else {
                                ep7.s1(i8).z(-photoViewer2.B5, null, null, null, null, 0.0d, null, null, null, null);
                            }
                            photoViewer2.A(false, false);
                            return;
                        }
                        TLRPC.Photo photo = (TLRPC.Photo) arrayList6.get(photoViewer2.R4);
                        if (photo != null) {
                            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                            tL_inputPhoto.id = photo.id;
                            tL_inputPhoto.access_hash = photo.access_hash;
                            byte[] bArr = photo.file_reference;
                            tL_inputPhoto.file_reference = bArr;
                            if (bArr == null) {
                                tL_inputPhoto.file_reference = new byte[0];
                            }
                            if (photoViewer2.B5 > 0) {
                                ep7.s1(photoViewer2.X).j0(tL_inputPhoto);
                            }
                            sr7 a0 = sr7.a0(photoViewer2.X);
                            a0.a.b(new xp7(a0, photoViewer2.B5, photo.id, (byte) 0));
                            arrayList2.remove(photoViewer2.R4);
                            photoViewer2.e7.remove(photoViewer2.R4);
                            photoViewer2.d7.remove(photoViewer2.R4);
                            arrayList3.remove(photoViewer2.R4);
                            arrayList6.remove(photoViewer2.R4);
                            if (arrayList2.isEmpty()) {
                                photoViewer2.A(false, false);
                            } else {
                                int i9 = photoViewer2.R4;
                                if (i9 >= arrayList6.size()) {
                                    i9 = arrayList6.size() - 1;
                                }
                                photoViewer2.R4 = -1;
                                photoViewer2.K1(i9);
                            }
                            if (message == null) {
                                v18.f(photoViewer2.X).k(42, new Object[0]);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } else if (!arrayList5.isEmpty() && photoViewer2.d != null) {
                    arrayList5.remove(photoViewer2.R4);
                    photoViewer2.d.A(photoViewer2.R4);
                    if (arrayList5.isEmpty()) {
                        photoViewer2.A(false, false);
                        return;
                    }
                    int i10 = photoViewer2.R4;
                    if (i10 >= arrayList5.size()) {
                        i10 = arrayList5.size() - 1;
                    }
                    photoViewer2.R4 = -1;
                    photoViewer2.K1(i10);
                    return;
                } else {
                    return;
                }
            case 13:
                ((PrivacyControlActivity) obj2).F0();
                ((SharedPreferences) obj).edit().putBoolean("privacyAlertShowed", true).commit();
                return;
            case 14:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                TLRPC.TL_payments_clearSavedInfo tL_payments_clearSavedInfo = new TLRPC.TL_payments_clearSavedInfo();
                boolean[] zArr2 = privacySettingsActivity.d0;
                tL_payments_clearSavedInfo.credentials = zArr2[1];
                tL_payments_clearSavedInfo.info = zArr2[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new ym7(privacySettingsActivity, (f3c) obj, (byte) 12));
                return;
            case 15:
                RectF rectF = ProfileActivity.v7;
                ((ProfileActivity) obj2).P2((gk2[]) obj);
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((z69) obj2).b;
                RectF rectF2 = ProfileActivity.v7;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.r4(false, false);
                return;
        }
    }

    @Override
    public final void run(long j) {
        TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
        tL_inlineButtonTypeUserProfile.user_id = j;
        ((hy9) this.b).a((String) this.c, tL_inlineButtonTypeUserProfile);
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        n19 n19Var = (n19) this.b;
        String str = (String) this.c;
        n19Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((rr7) arrayList.get(i3)).a;
            n19Var.q1.getSendMessagesHelper().q0(loa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        bp3Var.finishFragment();
        xo0.h(j);
        return true;
    }

    @Override
    public final Object then(Task task) {
        lu4 lu4Var = (lu4) this.b;
        String str = (String) this.c;
        synchronized (lu4Var) {
            ((rt) lu4Var.c).remove(str);
        }
        return task;
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        return false;
    }

    public kk8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
