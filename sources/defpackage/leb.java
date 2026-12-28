package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class leb implements mkb {
    public final kf9 a;
    public final yz8 b;
    public final int[] c;
    public final boolean d;
    public keb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public leb(kf9 kf9Var, boolean z) {
        this.c = new int[2];
        this.a = kf9Var;
        this.d = z;
        this.b = null;
    }

    public static leb a(kf9 kf9Var) {
        return new leb(kf9Var, false);
    }

    public final void b(nkb nkbVar) {
        View view = nkbVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof jeb) {
            int[] iArr = this.c;
            ((jeb) view).b(iArr);
            nkbVar.h = iArr[0];
            nkbVar.i = iArr[1] - this.s;
        } else if (view instanceof sn0) {
            nkbVar.h = ((sn0) view).i3;
            nkbVar.i = (view.getMeasuredHeight() - nkbVar.g.getPaddingBottom()) - this.s;
        } else {
            nkbVar.h = view.getPaddingTop();
            nkbVar.i = (nkbVar.g.getMeasuredHeight() - nkbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void c(boolean z) {
        keb kebVar = this.e;
        if (kebVar != null) {
            kebVar.c(z);
        }
    }

    @Override
    public final boolean h(long j, int i, int i2, int i3, nkb nkbVar) {
        zj3 zj3Var;
        ViewGroup viewGroup;
        boolean z;
        kkb kkbVar = null;
        nkbVar.a = null;
        nkbVar.b = null;
        nkbVar.c = null;
        nkbVar.e = null;
        kf9 kf9Var = this.a;
        if (kf9Var != null && (kf9Var.getParent() instanceof zj3)) {
            zj3Var = (zj3) kf9Var.getParent();
        } else {
            zj3Var = null;
        }
        if (zj3Var != null && !zj3Var.g()) {
            viewGroup = zj3Var.r;
        } else {
            viewGroup = kf9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof yj3) {
                    yj3 yj3Var = (yj3) childAt;
                    if (yj3Var.I == j) {
                        nkbVar.a = childAt;
                        nkbVar.b = yj3Var.r;
                        nkbVar.m = yj3Var.S;
                        nkbVar.d = yj3Var.V;
                        zj3 zj3Var2 = (zj3) yj3Var.getParent().getParent();
                        nkbVar.g = zj3Var2;
                        nkbVar.i = 0.0f;
                        nkbVar.h = 0.0f;
                        nkbVar.k = 1.0f;
                        if (yj3Var.K && zj3Var2.g()) {
                            nkbVar.f = new saa(new Path(), (byte) 23);
                            return true;
                        }
                        nkbVar.f = kkbVar;
                        return true;
                    }
                } else if (childAt instanceof xi3) {
                    xi3 xi3Var = (xi3) childAt;
                    ImageReceiver imageReceiver = xi3Var.c2;
                    q92 q92Var = xi3Var.x0;
                    int i5 = (xi3Var.getDialogId() > j ? 1 : (xi3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && xi3Var.U())) {
                        nkbVar.a = childAt;
                        nkbVar.m = q92Var;
                        nkbVar.b = imageReceiver;
                        nkbVar.g = (View) xi3Var.getParent();
                        if (z2) {
                            nkbVar.l = imageReceiver;
                            boolean z3 = q92Var.w;
                        }
                        nkbVar.k = 1.0f;
                        b(nkbVar);
                        return true;
                    }
                } else if (childAt instanceof od2) {
                    od2 od2Var = (od2) childAt;
                    if (od2Var.getMessageObject().j1() == i) {
                        nkbVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            nkbVar.c = od2Var.b8;
                        } else {
                            nkbVar.c = od2Var.getPhotoImage();
                        }
                        nkbVar.g = (View) od2Var.getParent();
                        nkbVar.k = 1.0f;
                        b(nkbVar);
                        return true;
                    }
                } else if (childAt instanceof om1) {
                    om1 om1Var = (om1) childAt;
                    if (om1Var.getMessageObject().j1() == i) {
                        nkbVar.a = childAt;
                        if (om1Var.getMessageObject().k.media.storyItem.noforwards) {
                            nkbVar.b = om1Var.getPhotoImage();
                        } else {
                            nkbVar.c = om1Var.getPhotoImage();
                        }
                        nkbVar.g = (View) om1Var.getParent();
                        nkbVar.k = 1.0f;
                        b(nkbVar);
                        return true;
                    }
                } else if ((childAt instanceof xqa) && kf9Var != null) {
                    xqa xqaVar = (xqa) childAt;
                    xa7 messageObject = xqaVar.getMessageObject();
                    if ((xqaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.J4() && messageObject.j1() == i2 && messageObject.l.dialogId == j)) {
                        re9 fastScroll = kf9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        nkbVar.a = childAt;
                        nkbVar.c = xqaVar.c;
                        nkbVar.e = new bd8(xqaVar, fastScroll, iArr, (byte) 15);
                        nkbVar.g = (View) xqaVar.getParent();
                        nkbVar.k = 1.0f;
                        b(nkbVar);
                        return true;
                    }
                } else if (childAt instanceof y5f) {
                    y5f y5fVar = (y5f) childAt;
                    if (y5fVar.getDialogId() == j) {
                        od0 od0Var = y5fVar.a;
                        nkbVar.a = od0Var;
                        nkbVar.m = y5fVar.a0;
                        nkbVar.b = od0Var.getImageReceiver();
                        nkbVar.g = (View) y5fVar.getParent();
                        nkbVar.k = 1.0f;
                        b(nkbVar);
                        return true;
                    }
                } else if (childAt instanceof sb9) {
                    sb9 sb9Var = (sb9) childAt;
                    cg0 cg0Var = sb9Var.h;
                    if (sb9Var.H != j) {
                        continue;
                    } else {
                        if (cg0Var != null && cg0Var.getImageReceiver() != null && cg0Var.getImageReceiver().W != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (sb9Var.n == i2 && z) {
                            nkbVar.a = cg0Var;
                            nkbVar.c = cg0Var.getImageReceiver();
                            nkbVar.g = (View) sb9Var.getParent();
                            float alphaInternal = sb9Var.getAlphaInternal() * sb9Var.getAlpha();
                            nkbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                nkbVar.j = paint;
                                paint.setColor(aje.u0(aje.b5, sb9Var.getResourcesProvider()));
                            }
                            b(nkbVar);
                            return true;
                        } else if (!z) {
                            rb9 rb9Var = sb9Var.c;
                            nkbVar.a = rb9Var;
                            nkbVar.m = sb9Var.I;
                            nkbVar.b = rb9Var.getImageReceiver();
                            nkbVar.g = (View) sb9Var.getParent();
                            float alphaInternal2 = sb9Var.getAlphaInternal() * sb9Var.getAlpha();
                            nkbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                nkbVar.j = paint2;
                                paint2.setColor(aje.u0(aje.b5, sb9Var.getResourcesProvider()));
                            }
                            b(nkbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof t39) {
                    t39 t39Var = (t39) childAt;
                    if (t39Var.getDialogId() == j) {
                        nkbVar.a = t39Var;
                        nkbVar.m = t39Var.y0;
                        nkbVar.b = t39Var.n;
                        nkbVar.g = (View) t39Var.getParent();
                        nkbVar.k = 1.0f;
                        b(nkbVar);
                        return true;
                    }
                } else if (childAt instanceof aab) {
                    aab aabVar = (aab) childAt;
                    if (aabVar.getPostInfo().b() == i2) {
                        nkbVar.a = aabVar.getImageView();
                        nkbVar.m = aabVar.getStoryAvatarParams();
                        nkbVar.c = aabVar.getImageView().getImageReceiver();
                        nkbVar.g = (View) aabVar.getParent();
                        nkbVar.k = 1.0f;
                        b(nkbVar);
                        return true;
                    }
                } else if (childAt instanceof kq6) {
                    kq6 kq6Var = (kq6) childAt;
                    if (kq6Var.getStoryItem() != null && kq6Var.getStoryItem().dialogId == j && kq6Var.getStoryItem().messageId == i) {
                        nkbVar.a = kq6Var.getAvatarImageView();
                        nkbVar.m = kq6Var.getStoryAvatarParams();
                        nkbVar.b = kq6Var.getAvatarImageView().getImageReceiver();
                        nkbVar.g = (View) kq6Var.getParent();
                        nkbVar.k = 1.0f;
                        b(nkbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                kkbVar = null;
            }
        }
        return false;
    }

    @Override
    public final void s(long j, int i, le8 le8Var) {
        ArrayList arrayList;
        int i2 = 0;
        kf9 kf9Var = this.a;
        if (kf9Var != null) {
            if (kf9Var.getParent() instanceof zj3) {
                zj3 zj3Var = (zj3) kf9Var.getParent();
                if (zj3Var.k(j)) {
                    zj3Var.f0.add(le8Var);
                    return;
                } else {
                    le8Var.run();
                    return;
                }
            } else if (kf9Var.getParent() instanceof cca) {
                cca ccaVar = (cca) kf9Var.getParent();
                mi4 mi4Var = ccaVar.y;
                yba ybaVar = ccaVar.x;
                if (ybaVar != null && (arrayList = ybaVar.c) != null && mi4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            vba vbaVar = (vba) arrayList.get(i2);
                            if (vbaVar != null) {
                                TL_stories.StoryReaction storyReaction = vbaVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && fj3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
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
                        int K0 = mi4Var.K0();
                        int M0 = mi4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            mi4Var.g1(i2, nm.M(60.0f));
                            kf9Var.post(le8Var);
                            return;
                        }
                    }
                }
                le8Var.run();
                return;
            }
        }
        if (this.d) {
            deb S1 = gj7.w1(b6f.w0).S1();
            ArrayList arrayList2 = S1.h;
            S1.u(arrayList2);
            Collections.sort(arrayList2, S1.J);
            yv7.f(S1.a).k(yv7.E5, new Object[0]);
        }
        le8Var.run();
    }

    public leb(yz8 yz8Var) {
        this.c = new int[2];
        this.b = yz8Var;
        this.a = null;
    }
}
