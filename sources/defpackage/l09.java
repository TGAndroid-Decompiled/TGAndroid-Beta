package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class l09 {
    public final int a;
    public final ImageReceiver b;
    public int c;
    public boolean d;
    public float e;
    public final un f;
    public final un g;
    public final un h;
    public float i;
    public float j;
    public float k;
    public final boolean l;
    public final RectF m;
    public final RectF n;

    public l09(ProfileStoriesView profileStoriesView, e0d e0dVar) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        nd0 nd0Var = new nd0((wue) null);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        this.c = 0;
        this.d = false;
        this.e = 1.0f;
        t43 t43Var = t43.h;
        this.f = new un(420L, profileStoriesView, t43Var);
        this.g = new un(420L, profileStoriesView, t43Var);
        this.h = new un(420L, profileStoriesView, t43Var);
        this.m = new RectF();
        this.n = new RectF();
        this.a = e0dVar.id;
        imageReceiver.o0(pm.M(200.0f));
        imageReceiver.n0(profileStoriesView);
        this.l = e0dVar.media instanceof ngc;
        if (profileStoriesView.y) {
            imageReceiver.H();
        }
        g65[] g65VarArr = h9b.a;
        mfc mfcVar = e0dVar.media;
        if (mfcVar instanceof ngc) {
            TLObject f2 = gg7.w1(imageReceiver.d).f2(e0dVar.dialogId);
            nd0Var.n(f2);
            imageReceiver.S(f2, nd0Var, null);
            return;
        }
        if (mfcVar != null) {
            TLRPC.Document document = mfcVar.document;
            if (document != null) {
                imageReceiver.X(tq5.d(le4.y(document.thumbs, pm.M(25.0f), false, null, true), e0dVar.media.document), "25_25", null, null, sq5.i(e0dVar.media.document.thumbs), 0L, null, e0dVar, 0);
                return;
            }
            photo = mfcVar.photo;
        } else {
            photo = null;
        }
        if (photo != null && (arrayList = photo.sizes) != null) {
            imageReceiver.W(null, null, tq5.j(le4.y(arrayList, pm.M(25.0f), false, null, true), photo), "25_25", null, null, sq5.i(photo.sizes), 0L, null, e0dVar, 0);
        } else {
            imageReceiver.f();
        }
    }
}
