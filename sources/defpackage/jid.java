package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class jid extends Fragment implements z86 {
    public static final WeakHashMap b = new WeakHashMap();
    public final qm8 a = new qm8();

    @Override
    public final void a(String str, v86 v86Var) {
        this.a.a(str, v86Var);
    }

    @Override
    public final v86 b(Class cls, String str) {
        return (v86) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (v86 v86Var : ((Map) this.a.b).values()) {
            v86Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (v86 v86Var : ((Map) this.a.b).values()) {
            v86Var.onActivityResult(i, i2, intent);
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
        qm8 qm8Var = this.a;
        qm8Var.a = (byte) 5;
        for (v86 v86Var : ((Map) qm8Var.b).values()) {
            v86Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        qm8 qm8Var = this.a;
        qm8Var.a = (byte) 3;
        for (v86 v86Var : ((Map) qm8Var.b).values()) {
            v86Var.onResume();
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
        qm8 qm8Var = this.a;
        qm8Var.a = (byte) 2;
        for (v86 v86Var : ((Map) qm8Var.b).values()) {
            v86Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        qm8 qm8Var = this.a;
        qm8Var.a = (byte) 4;
        for (v86 v86Var : ((Map) qm8Var.b).values()) {
            v86Var.onStop();
        }
    }
}
