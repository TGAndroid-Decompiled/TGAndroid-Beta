package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class kxd extends Fragment implements lg6 {
    public static final WeakHashMap b = new WeakHashMap();
    public final ov8 a = new ov8();

    @Override
    public final void a(String str, hg6 hg6Var) {
        this.a.a(str, hg6Var);
    }

    @Override
    public final hg6 b(Class cls, String str) {
        return (hg6) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (hg6 hg6Var : ((Map) this.a.b).values()) {
            hg6Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (hg6 hg6Var : ((Map) this.a.b).values()) {
            hg6Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.b(bundle);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        ov8 ov8Var = this.a;
        ov8Var.a = (byte) 5;
        for (hg6 hg6Var : ((Map) ov8Var.b).values()) {
            hg6Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ov8 ov8Var = this.a;
        ov8Var.a = (byte) 3;
        for (hg6 hg6Var : ((Map) ov8Var.b).values()) {
            hg6Var.onResume();
        }
    }

    @Override
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.a.c(bundle);
    }

    @Override
    public final void onStart() {
        super.onStart();
        ov8 ov8Var = this.a;
        ov8Var.a = (byte) 2;
        for (hg6 hg6Var : ((Map) ov8Var.b).values()) {
            hg6Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        ov8 ov8Var = this.a;
        ov8Var.a = (byte) 4;
        for (hg6 hg6Var : ((Map) ov8Var.b).values()) {
            hg6Var.onStop();
        }
    }
}
