package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public abstract class l77 extends p54 {
    public boolean A0;
    public TextureView B0;
    public boolean C0;
    public int D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public final SparseIntArray H0;
    public final j77 I0;
    public c77 J0;
    public c77 K0;
    public c77 L0;
    public c77 M0;
    public c77 N0;
    public c77 O0;
    public c77 P0;
    public c77 Q0;
    public final f77 v0;
    public final g77 w0;
    public final ArrayList x0;
    public final u77 y0;
    public boolean z0;

    public l77(Context context, PointF pointF, ArrayList arrayList, nn0 nn0Var, boolean z, k20 k20Var) {
        super(context, pointF);
        tw4 tw4Var;
        fac facVar;
        fac facVar2;
        Boolean C;
        jfc jfcVar;
        bnc bncVar;
        this.x0 = new ArrayList();
        this.D0 = 1;
        this.E0 = 1;
        this.F0 = true;
        this.G0 = ave.I.o();
        this.H0 = new SparseIntArray();
        y28 y28Var = (y28) this;
        this.I0 = new j77(y28Var);
        setRotation(0.0f);
        setScale(1.0f);
        for (int i = 0; i < arrayList.size(); i++) {
            z77 z77Var = (z77) arrayList.get(i);
            fac facVar3 = z77Var.k;
            int i2 = facVar3.date;
            if (facVar3 instanceof thc) {
                facVar2 = new fac();
            } else if (facVar3 instanceof whc) {
                facVar2 = new fac();
            } else {
                facVar = facVar3;
                C = bbb.C(z77Var);
                if (C != null && C.booleanValue() && (jfcVar = facVar.fwd_from) != null && (bncVar = jfcVar.from_id) != null) {
                    facVar.from_id = bncVar;
                    facVar.peer_id = bncVar;
                    facVar.flags &= -5;
                    facVar.fwd_from = null;
                }
                facVar.voiceTranscriptionOpen = false;
                int i3 = z77Var.K1;
                z77 z77Var2 = new z77(i3, facVar, z77Var.C, gg7.w1(i3).d, gg7.w1(z77Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
                z77Var2.b6();
                this.x0.add(z77Var2);
            }
            facVar2.id = facVar3.id;
            facVar2.from_id = facVar3.from_id;
            facVar2.peer_id = facVar3.peer_id;
            facVar2.date = facVar3.date;
            facVar2.expire_date = facVar3.expire_date;
            facVar2.action = facVar3.action;
            facVar2.message = facVar3.message;
            facVar2.media = facVar3.media;
            facVar2.flags = facVar3.flags;
            facVar2.flags2 = facVar3.flags2;
            facVar2.rich_message = facVar3.rich_message;
            facVar2.translatedRichMessage = facVar3.translatedRichMessage;
            facVar2.mentioned = facVar3.mentioned;
            facVar2.media_unread = facVar3.media_unread;
            facVar2.out = facVar3.out;
            facVar2.unread = facVar3.unread;
            facVar2.entities = facVar3.entities;
            facVar2.via_bot_name = facVar3.via_bot_name;
            facVar2.reply_markup = facVar3.reply_markup;
            facVar2.views = facVar3.views;
            facVar2.forwards = facVar3.forwards;
            facVar2.replies = facVar3.replies;
            facVar2.edit_date = facVar3.edit_date;
            facVar2.silent = facVar3.silent;
            facVar2.post = facVar3.post;
            facVar2.from_scheduled = facVar3.from_scheduled;
            facVar2.legacy = facVar3.legacy;
            facVar2.edit_hide = facVar3.edit_hide;
            facVar2.pinned = facVar3.pinned;
            facVar2.fwd_from = facVar3.fwd_from;
            facVar2.via_bot_id = facVar3.via_bot_id;
            facVar2.reply_to = facVar3.reply_to;
            facVar2.post_author = facVar3.post_author;
            facVar2.grouped_id = facVar3.grouped_id;
            facVar2.reactions = facVar3.reactions;
            facVar2.restriction_reason = facVar3.restriction_reason;
            facVar2.ttl_period = facVar3.ttl_period;
            facVar2.noforwards = facVar3.noforwards;
            facVar2.invert_media = facVar3.invert_media;
            facVar2.send_state = facVar3.send_state;
            facVar2.fwd_msg_id = facVar3.fwd_msg_id;
            facVar2.attachPath = facVar3.attachPath;
            facVar2.params = facVar3.params;
            facVar2.random_id = facVar3.random_id;
            facVar2.local_id = facVar3.local_id;
            facVar2.dialog_id = facVar3.dialog_id;
            facVar2.ttl = facVar3.ttl;
            facVar2.destroyTime = facVar3.destroyTime;
            facVar2.destroyTimeMillis = facVar3.destroyTimeMillis;
            facVar2.layer = facVar3.layer;
            facVar2.seq_in = facVar3.seq_in;
            facVar2.seq_out = facVar3.seq_out;
            facVar2.with_my_score = facVar3.with_my_score;
            facVar2.replyMessage = facVar3.replyMessage;
            facVar2.reqId = facVar3.reqId;
            facVar2.realId = facVar3.realId;
            facVar2.stickerVerified = facVar3.stickerVerified;
            facVar2.isThreadMessage = facVar3.isThreadMessage;
            facVar2.voiceTranscription = facVar3.voiceTranscription;
            facVar2.voiceTranscriptionOpen = facVar3.voiceTranscriptionOpen;
            facVar2.voiceTranscriptionRated = facVar3.voiceTranscriptionRated;
            facVar2.voiceTranscriptionFinal = facVar3.voiceTranscriptionFinal;
            facVar2.voiceTranscriptionForce = facVar3.voiceTranscriptionForce;
            facVar2.voiceTranscriptionId = facVar3.voiceTranscriptionId;
            facVar2.premiumEffectWasPlayed = facVar3.premiumEffectWasPlayed;
            facVar2.originalLanguage = facVar3.originalLanguage;
            facVar2.translatedToLanguage = facVar3.translatedToLanguage;
            facVar2.translatedText = facVar3.translatedText;
            facVar2.replyStory = facVar3.replyStory;
            facVar = facVar2;
            C = bbb.C(z77Var);
            if (C != null) {
                facVar.from_id = bncVar;
                facVar.peer_id = bncVar;
                facVar.flags &= -5;
                facVar.fwd_from = null;
            }
            facVar.voiceTranscriptionOpen = false;
            int i32 = z77Var.K1;
            z77 z77Var22 = new z77(i32, facVar, z77Var.C, gg7.w1(i32).d, gg7.w1(z77Var.K1).b, null, null, true, true, 0L, true, z, false, 0);
            z77Var22.b6();
            this.x0.add(z77Var22);
        }
        this.y0 = null;
        if (this.x0.size() > 1) {
            u77 u77Var = new u77();
            this.y0 = u77Var;
            u77Var.d.addAll(this.x0);
            u77Var.a = ((z77) this.x0.get(0)).h1();
            u77Var.a();
        }
        f77 f77Var = new f77(y28Var, context);
        this.v0 = f77Var;
        addView(f77Var, g2i.c(-1.0f, -1));
        g77 g77Var = new g77(y28Var, context, this.I0);
        this.w0 = g77Var;
        g77Var.setAdapter(new i77(y28Var, context, nn0Var, k20Var, z));
        qv qvVar = new qv(y28Var, (byte) 1);
        qvVar.O = new rv(y28Var, (byte) 12);
        g77Var.setLayoutManager(qvVar);
        g77Var.i(new di3((byte) 8));
        f77Var.addView(g77Var, g2i.c(-1.0f, -1));
        if (k20Var != null && k20Var.g) {
            ol3 ol3Var = new ol3(y28Var, (byte) 28);
            tw4 tw4Var2 = new tw4(y28Var, (byte) 18);
            k20Var.b = ol3Var;
            k20Var.c = tw4Var2;
            TextureView textureView = (TextureView) k20Var.a;
            if (textureView != null) {
                ol3Var.a(textureView);
            }
            if (k20Var.d && (tw4Var = (tw4) k20Var.c) != null) {
                tw4Var.a(Integer.valueOf(k20Var.e), Integer.valueOf(k20Var.f));
            }
        }
        k();
    }

    public hc2 getCell() {
        g77 g77Var = this.w0;
        if (g77Var != null) {
            for (int i = 0; i < g77Var.getChildCount(); i++) {
                if (g77Var.getChildAt(i) instanceof hc2) {
                    return (hc2) g77Var.getChildAt(i);
                }
            }
            return null;
        }
        return null;
    }

    @Override
    public final o54 a() {
        return new k77(this, getContext());
    }

    @Override
    public float getBounceScale() {
        return 0.02f;
    }

    @Override
    public pa9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        return new pa9(((getPositionX() * scaleX) - (((getScale() * getMeasuredWidth()) / 2.0f) * scaleX)) - pm.M(35.5f), ((getPositionY() * scaleX) - (((getScale() * getMeasuredHeight()) / 2.0f) * scaleX)) - pm.M(35.5f), (getScale() * getMeasuredWidth() * scaleX) + pm.M(71.0f), (getScale() * getMeasuredHeight() * scaleX) + pm.M(71.0f));
    }

    @Override
    public final void k() {
        setX(getPositionX() - (getMeasuredWidth() / 2.0f));
        setY(getPositionY() - (getMeasuredHeight() / 2.0f));
        m();
        if (this.A0) {
            s();
        }
    }

    @Override
    public final void onMeasure(int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l77.onMeasure(int, int):void");
    }

    public final float r(RectF rectF) {
        bya byaVar;
        float y;
        float f;
        float f2;
        float M;
        float f3 = 2.1474836E9f;
        float f4 = -2.1474836E9f;
        int i = 0;
        float f5 = 2.1474836E9f;
        float f6 = -2.1474836E9f;
        while (true) {
            g77 g77Var = this.w0;
            if (i < g77Var.getChildCount()) {
                View childAt = g77Var.getChildAt(i);
                boolean z = childAt instanceof hc2;
                f77 f77Var = this.v0;
                if (z) {
                    hc2 hc2Var = (hc2) childAt;
                    if (hc2Var.getMessageObject() != null && hc2Var.getMessageObject().u4() && hc2Var.getPhotoImage() != null) {
                        f = hc2Var.getX() + f77Var.getX() + hc2Var.getPhotoImage().O0;
                        f2 = hc2Var.getPhotoImage().v() + hc2Var.getX() + f77Var.getX();
                        M = hc2Var.getY() + f77Var.getY() + hc2Var.getPhotoImage().P0;
                        y = hc2Var.getPhotoImage().w() + hc2Var.getY() + f77Var.getY();
                    } else {
                        float x = childAt.getX() + f77Var.getX() + hc2Var.getBackgroundDrawableLeft() + pm.M(1.0f);
                        if (this.y0 == null) {
                            x += pm.M(8.0f);
                        }
                        float x2 = ((childAt.getX() + f77Var.getX()) + hc2Var.getBackgroundDrawableRight()) - pm.M(1.66f);
                        float y2 = childAt.getY() + f77Var.getY() + hc2Var.getBackgroundDrawableTop();
                        y = ((childAt.getY() + f77Var.getY()) + hc2Var.getBackgroundDrawableBottom()) - pm.M(1.0f);
                        f = x;
                        f2 = x2;
                        M = pm.M(2.0f) + y2;
                    }
                    f3 = Math.min(Math.min(f3, f), f2);
                    f6 = Math.max(Math.max(f6, f), f2);
                    f5 = Math.min(Math.min(f5, M), y);
                    f4 = Math.max(Math.max(f4, M), y);
                } else if (childAt instanceof wl1) {
                    wl1 wl1Var = (wl1) childAt;
                    if (wl1Var instanceof hf2) {
                        hf2 hf2Var = (hf2) wl1Var;
                        if (hf2Var.B0 != null && (byaVar = hf2Var.H0) != null && byaVar.Q != null) {
                            float x3 = wl1Var.getX() + f77Var.getX() + wl1Var.getBoundsLeft();
                            float x4 = wl1Var.getX() + f77Var.getX() + wl1Var.getBoundsRight();
                            float y3 = wl1Var.getY() + f77Var.getY();
                            float y4 = wl1Var.getY() + f77Var.getY() + wl1Var.getMeasuredHeight();
                            f3 = Math.min(Math.min(f3, x3), x4);
                            f6 = Math.max(Math.max(f6, x3), x4);
                            f5 = Math.min(Math.min(f5, y3), y4);
                            f4 = Math.max(Math.max(f4, y3), y4);
                        }
                    }
                }
                i++;
            } else {
                rectF.set(f3, f5, f6, f4);
                return pm.M(oia.U0);
            }
        }
    }

    public final void s() {
        g77 g77Var = this.w0;
        g77Var.invalidate();
        for (int i = 0; i < g77Var.getChildCount(); i++) {
            g77Var.getChildAt(i).invalidate();
        }
    }

    public void setupTheme(defpackage.bbb r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l77.setupTheme(bbb):void");
    }
}
