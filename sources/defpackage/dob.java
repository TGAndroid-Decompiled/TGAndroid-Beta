package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class dob implements gub {
    public final bn9 a;
    public final i79 b;
    public final int[] c;
    public final boolean d;
    public cob e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public dob(bn9 bn9Var, boolean z) {
        this.c = new int[2];
        this.a = bn9Var;
        this.d = z;
        this.b = null;
    }

    public static dob a(bn9 bn9Var) {
        return new dob(bn9Var, false);
    }

    public final void b(hub hubVar) {
        View view = hubVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof bob) {
            int[] iArr = this.c;
            ((bob) view).b(iArr);
            hubVar.h = iArr[0];
            hubVar.i = iArr[1] - this.s;
        } else if (view instanceof sn0) {
            hubVar.h = ((sn0) view).j3;
            hubVar.i = (view.getMeasuredHeight() - hubVar.g.getPaddingBottom()) - this.s;
        } else {
            hubVar.h = view.getPaddingTop();
            hubVar.i = (hubVar.g.getMeasuredHeight() - hubVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void b0(long j, int i, hl8 hl8Var) {
        ArrayList arrayList;
        int i2 = 0;
        bn9 bn9Var = this.a;
        if (bn9Var != null) {
            if (bn9Var.getParent() instanceof zl3) {
                zl3 zl3Var = (zl3) bn9Var.getParent();
                if (zl3Var.k(j)) {
                    zl3Var.f0.add(hl8Var);
                    return;
                } else {
                    hl8Var.run();
                    return;
                }
            } else if (bn9Var.getParent() instanceof uka) {
                uka ukaVar = (uka) bn9Var.getParent();
                il4 il4Var = ukaVar.y;
                qka qkaVar = ukaVar.x;
                if (qkaVar != null && (arrayList = qkaVar.c) != null && il4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            nka nkaVar = (nka) arrayList.get(i2);
                            if (nkaVar != null) {
                                TL_stories.StoryReaction storyReaction = nkaVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && gl3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i2++;
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    if (i2 >= 0) {
                        int K0 = il4Var.K0();
                        int M0 = il4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            il4Var.g1(i2, cm.M(60.0f));
                            bn9Var.post(hl8Var);
                            return;
                        }
                    }
                }
                hl8Var.run();
                return;
            }
        }
        if (this.d) {
            vnb O1 = ep7.s1(ztc.w0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            v18.f(O1.a).k(v18.A5, new Object[0]);
        }
        hl8Var.run();
    }

    @Override
    public final void h(boolean z) {
        cob cobVar = this.e;
        if (cobVar != null) {
            cobVar.h(z);
        }
    }

    @Override
    public final boolean s(long j, int i, int i2, int i3, hub hubVar) {
        zl3 zl3Var;
        ViewGroup viewGroup;
        boolean z;
        eub eubVar = null;
        hubVar.a = null;
        hubVar.b = null;
        hubVar.c = null;
        hubVar.e = null;
        bn9 bn9Var = this.a;
        if (bn9Var != null && (bn9Var.getParent() instanceof zl3)) {
            zl3Var = (zl3) bn9Var.getParent();
        } else {
            zl3Var = null;
        }
        if (zl3Var != null && !zl3Var.g()) {
            viewGroup = zl3Var.r;
        } else {
            viewGroup = bn9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof yl3) {
                    yl3 yl3Var = (yl3) childAt;
                    if (yl3Var.I == j) {
                        hubVar.a = childAt;
                        hubVar.b = yl3Var.r;
                        hubVar.m = yl3Var.S;
                        hubVar.d = yl3Var.V;
                        zl3 zl3Var2 = (zl3) yl3Var.getParent().getParent();
                        hubVar.g = zl3Var2;
                        hubVar.i = 0.0f;
                        hubVar.h = 0.0f;
                        hubVar.k = 1.0f;
                        if (yl3Var.K && zl3Var2.g()) {
                            hubVar.f = new uva(new Path(), (byte) 20);
                            return true;
                        }
                        hubVar.f = eubVar;
                        return true;
                    }
                } else if (childAt instanceof yk3) {
                    yk3 yk3Var = (yk3) childAt;
                    ImageReceiver imageReceiver = yk3Var.b2;
                    qk3 qk3Var = yk3Var.x0;
                    int i5 = (yk3Var.getDialogId() > j ? 1 : (yk3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && yk3Var.U())) {
                        hubVar.a = childAt;
                        hubVar.m = qk3Var;
                        hubVar.b = imageReceiver;
                        hubVar.g = (View) yk3Var.getParent();
                        if (z2) {
                            hubVar.l = imageReceiver;
                            boolean z3 = qk3Var.w;
                        }
                        hubVar.k = 1.0f;
                        b(hubVar);
                        return true;
                    }
                } else if (childAt instanceof bf2) {
                    bf2 bf2Var = (bf2) childAt;
                    if (bf2Var.getMessageObject().f1() == i) {
                        hubVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            hubVar.c = bf2Var.b8;
                        } else {
                            hubVar.c = bf2Var.getPhotoImage();
                        }
                        hubVar.g = (View) bf2Var.getParent();
                        hubVar.k = 1.0f;
                        b(hubVar);
                        return true;
                    }
                } else if (childAt instanceof hn1) {
                    hn1 hn1Var = (hn1) childAt;
                    if (hn1Var.getMessageObject().f1() == i) {
                        hubVar.a = childAt;
                        if (hn1Var.getMessageObject().k.media.storyItem.noforwards) {
                            hubVar.b = hn1Var.getPhotoImage();
                        } else {
                            hubVar.c = hn1Var.getPhotoImage();
                        }
                        hubVar.g = (View) hn1Var.getParent();
                        hubVar.k = 1.0f;
                        b(hubVar);
                        return true;
                    }
                } else if ((childAt instanceof p0b) && bn9Var != null) {
                    p0b p0bVar = (p0b) childAt;
                    ug7 messageObject = p0bVar.getMessageObject();
                    if ((p0bVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.B4() && messageObject.f1() == i2 && messageObject.l.dialogId == j)) {
                        im9 fastScroll = bn9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        hubVar.a = childAt;
                        hubVar.c = p0bVar.c;
                        hubVar.e = new xj8(p0bVar, fastScroll, iArr, (byte) 15);
                        hubVar.g = (View) p0bVar.getParent();
                        hubVar.k = 1.0f;
                        b(hubVar);
                        return true;
                    }
                } else if (childAt instanceof wtc) {
                    wtc wtcVar = (wtc) childAt;
                    if (wtcVar.getDialogId() == j) {
                        gd0 gd0Var = wtcVar.a;
                        hubVar.a = gd0Var;
                        hubVar.m = wtcVar.a0;
                        hubVar.b = gd0Var.getImageReceiver();
                        hubVar.g = (View) wtcVar.getParent();
                        hubVar.k = 1.0f;
                        b(hubVar);
                        return true;
                    }
                } else if (childAt instanceof ej9) {
                    ej9 ej9Var = (ej9) childAt;
                    xf0 xf0Var = ej9Var.h;
                    if (ej9Var.H != j) {
                        continue;
                    } else {
                        if (xf0Var != null && xf0Var.getImageReceiver() != null && xf0Var.getImageReceiver().W != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (ej9Var.n == i2 && z) {
                            hubVar.a = xf0Var;
                            hubVar.c = xf0Var.getImageReceiver();
                            hubVar.g = (View) ej9Var.getParent();
                            float alphaInternal = ej9Var.getAlphaInternal() * ej9Var.getAlpha();
                            hubVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                hubVar.j = paint;
                                paint.setColor(j6c.u0(j6c.b5, ej9Var.getResourcesProvider()));
                            }
                            b(hubVar);
                            return true;
                        } else if (!z) {
                            dj9 dj9Var = ej9Var.c;
                            hubVar.a = dj9Var;
                            hubVar.m = ej9Var.I;
                            hubVar.b = dj9Var.getImageReceiver();
                            hubVar.g = (View) ej9Var.getParent();
                            float alphaInternal2 = ej9Var.getAlphaInternal() * ej9Var.getAlpha();
                            hubVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                hubVar.j = paint2;
                                paint2.setColor(j6c.u0(j6c.b5, ej9Var.getResourcesProvider()));
                            }
                            b(hubVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof cb9) {
                    cb9 cb9Var = (cb9) childAt;
                    if (cb9Var.getDialogId() == j) {
                        hubVar.a = cb9Var;
                        hubVar.m = cb9Var.y0;
                        hubVar.b = cb9Var.n;
                        hubVar.g = (View) cb9Var.getParent();
                        hubVar.k = 1.0f;
                        b(hubVar);
                        return true;
                    }
                } else if (childAt instanceof qjb) {
                    qjb qjbVar = (qjb) childAt;
                    if (qjbVar.getPostInfo().b() == i2) {
                        hubVar.a = qjbVar.getImageView();
                        hubVar.m = qjbVar.getStoryAvatarParams();
                        hubVar.c = qjbVar.getImageView().getImageReceiver();
                        hubVar.g = (View) qjbVar.getParent();
                        hubVar.k = 1.0f;
                        b(hubVar);
                        return true;
                    }
                } else if (childAt instanceof ov6) {
                    ov6 ov6Var = (ov6) childAt;
                    if (ov6Var.getStoryItem() != null && ov6Var.getStoryItem().dialogId == j && ov6Var.getStoryItem().messageId == i) {
                        hubVar.a = ov6Var.getAvatarImageView();
                        hubVar.m = ov6Var.getStoryAvatarParams();
                        hubVar.b = ov6Var.getAvatarImageView().getImageReceiver();
                        hubVar.g = (View) ov6Var.getParent();
                        hubVar.k = 1.0f;
                        b(hubVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                eubVar = null;
            }
        }
        return false;
    }

    public dob(i79 i79Var) {
        this.c = new int[2];
        this.b = i79Var;
        this.a = null;
    }
}
